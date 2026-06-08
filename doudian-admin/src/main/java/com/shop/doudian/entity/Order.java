package com.shop.doudian.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_order")
public class Order {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String orderNo;

    private String goodsName;

    private String customerName;

    private BigDecimal orderAmount;

    private BigDecimal refundAmount;

    private BigDecimal refundRate;

    private String refundReason;

    private LocalDateTime orderTime;

    private String status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

}