package com.lab.lab_backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 缺失物品表
 */
@Data
@TableName("missing_item")
public class MissingItem implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 缺失物品ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 物品名称
     */
    private String itemName;

    /**
     * 规格
     */
    private String specification;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 用途说明
     */
    private String usagePurpose;

    /**
     * 缺失原因
     */
    private String missingReason;

    /**
     * 登记人ID
     */
    private Long userId;

    /**
     * 实验室ID
     */
    private Long laboratoryId;

    /**
     * 状态：1-待处理，2-已采购，3-已驳回
     */
    private Integer status;

    /**
     * 处理人ID
     */
    private Long handlerId;

    /**
     * 处理时间
     */
    private LocalDateTime handleTime;

    /**
     * 处理意见
     */
    private String handleComment;

    /**
     * 附件URL
     */
    private String attachmentUrl;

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

