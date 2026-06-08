package com.shop.doudian.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shop.doudian.entity.Ad;
import com.shop.doudian.mapper.AdMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdService {

    private final AdMapper adMapper;

    public List<Ad> getGoodsRoi(String goodsName) {
        LambdaQueryWrapper<Ad> wrapper = new LambdaQueryWrapper<>();
        if (goodsName != null && !goodsName.isEmpty()) {
            wrapper.like(Ad::getGoodsName, goodsName);
        }
        wrapper.orderByDesc(Ad::getCreateTime);
        return adMapper.selectList(wrapper);
    }

}