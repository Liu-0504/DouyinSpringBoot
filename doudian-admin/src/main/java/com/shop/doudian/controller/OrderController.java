package com.shop.doudian.controller;

import com.shop.doudian.common.Result;
import com.shop.doudian.entity.Order;
import com.shop.doudian.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/badAfterSale")
    public Result<List<Order>> getBadAfterSale() {
        log.info("查询异常售后订单");
        List<Order> result = orderService.getBadAfterSale();
        return Result.success(result);
    }

}