package com.shop.doudian.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_ad")
public class Ad {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String goodsName;

    private BigDecimal planCost;

    private BigDecimal dealAmount;

    private BigDecimal refundAmount;

    private BigDecimal realRoi;

    private BigDecimal customerCost;

    private Integer orders;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

}