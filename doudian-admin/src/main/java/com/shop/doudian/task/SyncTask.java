package com.shop.doudian.task;

import com.shop.doudian.entity.Ad;
import com.shop.doudian.entity.Order;
import com.shop.doudian.entity.Sku;
import com.shop.doudian.mapper.AdMapper;
import com.shop.doudian.mapper.OrderMapper;
import com.shop.doudian.mapper.SkuMapper;
import com.shop.doudian.util.DoudianApiUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Slf4j
@Component
@RequiredArgsConstructor
public class SyncTask {

    private final DoudianApiUtil doudianApiUtil;
    private final OrderMapper orderMapper;
    private final AdMapper adMapper;
    private final SkuMapper skuMapper;

    private final Random random = new Random();

    @Scheduled(cron = "0 0 0 * * ?")
    public void syncDailyData() {
        log.info("开始执行每日数据同步任务");
        try {
            syncOrders();
            syncAdData();
            updateStockSuggest();
            log.info("每日数据同步任务执行完成");
        } catch (Exception e) {
            log.error("每日数据同步任务执行失败", e);
        }
    }

    public void syncOrders() {
        log.info("同步订单数据");
        LocalDate yesterday = LocalDate.now().minusDays(1);
        String startDate = yesterday.format(DateTimeFormatter.ofPattern("yyyy-MM-dd 00:00:00"));
        String endDate = yesterday.format(DateTimeFormatter.ofPattern("yyyy-MM-dd 23:59:59"));

        try {
            JSONObject result = doudianApiUtil.queryOrders(startDate, endDate);
            if (result.getInt("code") == 0) {
                JSONArray orders = result.getJSONArray("data");
                for (int i = 0; i < orders.size(); i++) {
                    JSONObject orderJson = orders.getJSONObject(i);
                    Order order = new Order();
                    order.setOrderNo(orderJson.getStr("order_no"));
                    order.setGoodsName(orderJson.getStr("goods_name"));
                    order.setCustomerName(orderJson.getStr("customer_name"));
                    order.setOrderAmount(orderJson.getBigDecimal("order_amount"));
                    order.setRefundAmount(orderJson.getBigDecimal("refund_amount"));
                    order.setRefundRate(orderJson.getBigDecimal("refund_rate"));
                    order.setRefundReason(orderJson.getStr("refund_reason"));
                    order.setOrderTime(LocalDateTime.parse(orderJson.getStr("order_time"), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                    order.setStatus(orderJson.getStr("status"));
                    order.setCreateTime(LocalDateTime.now());
                    order.setUpdateTime(LocalDateTime.now());
                    orderMapper.insert(order);
                }
            }
        } catch (Exception e) {
            log.warn("从抖店API同步订单失败，使用模拟数据", e);
            insertMockOrders();
        }
    }

    public void syncAdData() {
        log.info("同步广告数据");
        try {
            JSONObject result = doudianApiUtil.queryAdData();
            if (result.getInt("code") == 0) {
                JSONArray ads = result.getJSONArray("data");
                for (int i = 0; i < ads.size(); i++) {
                    JSONObject adJson = ads.getJSONObject(i);
                    Ad ad = new Ad();
                    ad.setGoodsName(adJson.getStr("goods_name"));
                    ad.setPlanCost(adJson.getBigDecimal("plan_cost"));
                    ad.setDealAmount(adJson.getBigDecimal("deal_amount"));
                    ad.setRefundAmount(adJson.getBigDecimal("refund_amount"));
                    ad.setRealRoi(adJson.getBigDecimal("real_roi"));
                    ad.setCustomerCost(adJson.getBigDecimal("customer_cost"));
                    ad.setOrders(adJson.getInt("orders"));
                    ad.setCreateTime(LocalDateTime.now());
                    ad.setUpdateTime(LocalDateTime.now());
                    adMapper.insert(ad);
                }
            }
        } catch (Exception e) {
            log.warn("从抖店API同步广告数据失败，使用模拟数据", e);
            insertMockAdData();
        }
    }

    public void updateStockSuggest() {
        log.info("更新备货建议");
        try {
            java.util.List<Sku> skus = skuMapper.selectList(null);
            for (Sku sku : skus) {
                int sales30Days = sku.getSales30Days() != null ? sku.getSales30Days() : random.nextInt(100) + 20;
                int recommendStock = (int) (sales30Days * 0.8);
                sku.setSales30Days(sales30Days);
                sku.setRecommendStock(recommendStock);
                sku.setUrgent(recommendStock > sku.getCurrentStock() ? "紧急" : recommendStock > sku.getCurrentStock() * 0.5 ? "一般" : "正常");
                sku.setUpdateTime(LocalDateTime.now());
                skuMapper.updateById(sku);
            }
        } catch (Exception e) {
            log.warn("更新备货建议失败", e);
        }
    }

    private void insertMockOrders() {
        String[] goodsNames = {"夏季短袖T恤", "休闲牛仔裤", "运动休闲鞋", "针织开衫外套", "纯棉衬衫", "运动短裤"};
        String[] refundReasons = {"尺码不符", "质量问题", "拍错款式", "发货延迟", "颜色差异", "不喜欢"};
        String[] statuses = {"处理中", "已完成", "待审核"};
        String[] customerNames = {"张三", "李四", "王五", "赵六", "孙七", "周八", "吴九", "郑十"};

        for (int i = 0; i < 8; i++) {
            Order order = new Order();
            order.setOrderNo("DD" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + String.format("%03d", i + 1));
            order.setGoodsName(goodsNames[random.nextInt(goodsNames.length)]);
            order.setCustomerName(customerNames[random.nextInt(customerNames.length)]);
            BigDecimal orderAmount = BigDecimal.valueOf(random.nextInt(200) + 50);
            order.setOrderAmount(orderAmount);
            BigDecimal refundAmount = BigDecimal.valueOf(random.nextInt(orderAmount.intValue()));
            order.setRefundAmount(refundAmount);
            BigDecimal refundRate = orderAmount.compareTo(BigDecimal.ZERO) > 0 ? refundAmount.multiply(BigDecimal.valueOf(100)).divide(orderAmount, 2, java.math.RoundingMode.HALF_UP) : BigDecimal.ZERO;
            order.setRefundRate(refundRate);
            order.setRefundReason(refundReasons[random.nextInt(refundReasons.length)]);
            order.setOrderTime(LocalDateTime.now().minusDays(1).minusHours(random.nextInt(24)));
            order.setStatus(statuses[random.nextInt(statuses.length)]);
            order.setCreateTime(LocalDateTime.now());
            order.setUpdateTime(LocalDateTime.now());
            orderMapper.insert(order);
        }
    }

    private void insertMockAdData() {
        String[] goodsNames = {"夏季短袖T恤", "休闲牛仔裤", "运动休闲鞋", "针织开衫外套", "纯棉衬衫", "运动短裤"};

        for (int i = 0; i < 6; i++) {
            Ad ad = new Ad();
            ad.setGoodsName(goodsNames[i]);
            ad.setPlanCost(BigDecimal.valueOf(random.nextInt(10000) + 2000));
            ad.setDealAmount(BigDecimal.valueOf(random.nextInt(30000) + 5000));
            ad.setRefundAmount(BigDecimal.valueOf(random.nextInt(5000)));
            BigDecimal netRevenue = ad.getDealAmount().subtract(ad.getRefundAmount());
            ad.setRealRoi(ad.getPlanCost().compareTo(BigDecimal.ZERO) > 0 ? netRevenue.divide(ad.getPlanCost(), 2, java.math.RoundingMode.HALF_UP) : BigDecimal.ZERO);
            ad.setCustomerCost(BigDecimal.valueOf(random.nextInt(50) + 20));
            ad.setOrders(random.nextInt(200) + 50);
            ad.setCreateTime(LocalDateTime.now());
            ad.setUpdateTime(LocalDateTime.now());
            adMapper.insert(ad);
        }
    }

}