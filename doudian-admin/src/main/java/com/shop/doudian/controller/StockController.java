package com.shop.doudian.controller;

import com.shop.doudian.common.Result;
import com.shop.doudian.entity.Sku;
import com.shop.doudian.service.StockService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/stock")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping("/getSuggest")
    public Result<List<Sku>> getSuggest(@RequestParam(required = false) String goodsName) {
        log.info("查询备货建议数据, goodsName: {}", goodsName);
        List<Sku> result = stockService.getSuggest(goodsName);
        return Result.success(result);
    }

}