package com.lab.lab_backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 实验室表
 */
@Data
@TableName("laboratory")
public class Laboratory implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 实验室ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 实验室名称
     */
    private String labName;

    /**
     * 实验室编号
     */
    private String labCode;

    /**
     * 所在楼栋
     */
    private String building;

    /**
     * 房间号
     */
    private String roomNumber;

    /**
     * 负责人ID
     */
    private Long managerId;

    /**
     * 实验室描述
     */
    private String description;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;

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

