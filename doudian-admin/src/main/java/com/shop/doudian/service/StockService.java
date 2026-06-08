package com.shop.doudian.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shop.doudian.entity.Sku;
import com.shop.doudian.mapper.SkuMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class StockService {

    private final SkuMapper skuMapper;

    public List<Sku> getSuggest(String goodsName) {
        LambdaQueryWrapper<Sku> wrapper = new LambdaQueryWrapper<>();
        if (goodsName != null && !goodsName.isEmpty()) {
            wrapper.like(Sku::getGoodsName, goodsName);
        }
        wrapper.orderByDesc(Sku::getUrgent);
        return skuMapper.selectList(wrapper);
    }

}