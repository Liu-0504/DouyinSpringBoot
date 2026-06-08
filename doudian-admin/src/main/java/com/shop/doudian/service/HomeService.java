package com.shop.doudian.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shop.doudian.entity.Ad;
import com.shop.doudian.entity.Order;
import com.shop.doudian.mapper.AdMapper;
import com.shop.doudian.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class HomeService {

    private final OrderMapper orderMapper;
    private final AdMapper adMapper;

    public Map<String, Object> getTotal() {
        Map<String, Object> result = new HashMap<>();

        LambdaQueryWrapper<Order> orderWrapper = new LambdaQueryWrapper<>();
        orderWrapper.select(
            com.shop.doudian.entity.Order::getOrderAmount,
            com.shop.doudian.entity.Order::getRefundAmount
        );
        java.util.List<Order> orders = orderMapper.selectList(orderWrapper);

        BigDecimal todayRevenue = BigDecimal.ZERO;
        BigDecimal totalRefund = BigDecimal.ZERO;
        for (Order order : orders) {
            if (order.getOrderAmount() != null) {
                todayRevenue = todayRevenue.add(order.getOrderAmount());
            }
            if (order.getRefundAmount() != null) {
                totalRefund = totalRefund.add(order.getRefundAmount());
            }
        }

        BigDecimal netRevenue = todayRevenue.subtract(totalRefund);

        LambdaQueryWrapper<Ad> adWrapper = new LambdaQueryWrapper<>();
        adWrapper.select(Ad::getPlanCost);
        java.util.List<Ad> ads = adMapper.selectList(adWrapper);

        BigDecimal adCost = BigDecimal.ZERO;
        for (Ad ad : ads) {
            if (ad.getPlanCost() != null) {
                adCost = adCost.add(ad.getPlanCost());
            }
        }

        BigDecimal overallRoi = BigDecimal.ZERO;
        if (adCost.compareTo(BigDecimal.ZERO) > 0) {
            overallRoi = netRevenue.divide(adCost, 2, RoundingMode.HALF_UP);
        }

        result.put("todayRevenue", netRevenue.doubleValue());
        result.put("adCost", adCost.doubleValue());
        result.put("overallRoi", overallRoi.doubleValue());

        return result;
    }

}