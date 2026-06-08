package com.shop.doudian.controller;

import com.shop.doudian.common.Result;
import com.shop.doudian.service.HomeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/home")
@RequiredArgsConstructor
public class HomeController {

    private final HomeService homeService;

    @GetMapping("/getTotal")
    public Result<Map<String, Object>> getTotal() {
        log.info("查询首页统计数据");
        Map<String, Object> result = homeService.getTotal();
        return Result.success(result);
    }

}