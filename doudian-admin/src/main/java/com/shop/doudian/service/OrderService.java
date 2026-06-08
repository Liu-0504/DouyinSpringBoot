package com.shop.doudian.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shop.doudian.entity.Order;
import com.shop.doudian.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderMapper orderMapper;

    public List<Order> getBadAfterSale() {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.gt(Order::getRefundRate, BigDecimal.valueOf(50));
        wrapper.orderByDesc(Order::getRefundRate);
        return orderMapper.selectList(wrapper);
    }

}