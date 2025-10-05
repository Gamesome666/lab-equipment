package com.lab.lab_backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 设备表
 */
@Data
@TableName("equipment")
public class Equipment implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 设备ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 设备编号
     */
    private String equipmentCode;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 分类ID
     */
    private Long categoryId;

    /**
     * 所属实验室ID
     */
    private Long laboratoryId;

    /**
     * 型号
     */
    private String model;

    /**
     * 规格
     */
    private String specification;

    /**
     * 品牌
     */
    private String brand;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 购买日期
     */
    private LocalDate purchaseDate;

    /**
     * 保修期（月）
     */
    private Integer warrantyPeriod;

    /**
     * 状态：1-在库，2-借出，3-维修，4-报废
     */
    private Integer status;

    /**
     * 存放位置
     */
    private String position;

    /**
     * 设备图片URL
     */
    private String imageUrl;

    /**
     * 二维码
     */
    private String qrCode;

    /**
     * 设备描述
     */
    private String description;

    /**
     * 逻辑删除
     */
    @TableLogic
    private Integer deleted;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}

