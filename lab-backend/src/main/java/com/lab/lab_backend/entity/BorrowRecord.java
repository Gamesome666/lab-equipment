package com.lab.lab_backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 借用记录表
 */
@Data
@TableName("borrow_record")
public class BorrowRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 借用记录ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 借用单号
     */
    private String recordCode;

    /**
     * 设备ID
     */
    private Long equipmentId;

    /**
     * 借用人ID
     */
    private Long userId;

    /**
     * 借用原因
     */
    private String borrowReason;

    /**
     * 借用时间
     */
    private LocalDateTime borrowDate;

    /**
     * 预计归还时间
     */
    private LocalDateTime expectedReturnDate;

    /**
     * 实际归还时间
     */
    private LocalDateTime actualReturnDate;

    /**
     * 状态：1-待审批，2-已批准，3-已拒绝，4-已借出，5-已归还，6-已逾期
     */
    private Integer status;

    /**
     * 审批人ID
     */
    private Long approverId;

    /**
     * 审批时间
     */
    private LocalDateTime approvalTime;

    /**
     * 审批意见
     */
    private String approvalComment;

    /**
     * 归还状态：1-完好，2-轻微损坏，3-严重损坏
     */
    private Integer returnCondition;

    /**
     * 损坏描述
     */
    private String damageDescription;

    /**
     * 赔偿金额
     */
    private BigDecimal compensationAmount;

    /**
     * 备注
     */
    private String remark;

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

