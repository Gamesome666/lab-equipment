package com.lab.lab_backend.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.lab.lab_backend.entity.BorrowRecord;

/**
 * 借用记录服务接口
 */
public interface BorrowRecordService extends IService<BorrowRecord> {

    /**
     * 分页查询借用记录
     * @param page 页码
     * @param size 每页大小
     * @param userId 用户ID（可选，查询指定用户的借用记录）
     * @param status 状态
     * @return 借用记录列表
     */
    Page<BorrowRecord> getBorrowPage(Integer page, Integer size, Long userId, Integer status);

    /**
     * 创建借用申请
     * @param borrowRecord 借用记录
     * @return 创建结果
     */
    boolean createBorrowRequest(BorrowRecord borrowRecord);

    /**
     * 审批借用申请
     * @param recordId 记录ID
     * @param approverId 审批人ID
     * @param status 审批状态（2-通过，3-拒绝）
     * @param comment 审批意见
     * @return 审批结果
     */
    boolean approveBorrowRequest(Long recordId, Long approverId, Integer status, String comment);

    /**
     * 设备归还
     * @param recordId 记录ID
     * @param returnCondition 归还状态
     * @param damageDescription 损坏描述
     * @return 归还结果
     */
    boolean returnEquipment(Long recordId, Integer returnCondition, String damageDescription);
}

