package com.shop.doudian.controller;

import com.shop.doudian.common.Result;
import com.shop.doudian.entity.Ad;
import com.shop.doudian.service.AdService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/ad")
@RequiredArgsConstructor
public class AdController {

    private final AdService adService;

    @GetMapping("/goodsRoi")
    public Result<List<Ad>> getGoodsRoi(@RequestParam(required = false) String goodsName) {
        log.info("查询单品投产数据, goodsName: {}", goodsName);
        List<Ad> result = adService.getGoodsRoi(goodsName);
        return Result.success(result);
    }

}