package com.shop.doudian.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_sku")
public class Sku {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String goodsName;

    private String size;

    private Integer currentStock;

    @TableField("sales_30_days")
    private Integer sales30Days;

    private BigDecimal returnRate;

    private Integer recommendStock;

    private String urgent;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

}