package com.lab.lab_backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lab.lab_backend.entity.BorrowRecord;
import com.lab.lab_backend.mapper.BorrowRecordMapper;
import com.lab.lab_backend.service.BorrowRecordService;
import com.lab.lab_backend.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 借用记录服务实现类
 */
@Service
public class BorrowRecordServiceImpl extends ServiceImpl<BorrowRecordMapper, BorrowRecord> implements BorrowRecordService {

    @Autowired
    private EquipmentService equipmentService;

    @Override
    public Page<BorrowRecord> getBorrowPage(Integer page, Integer size, Long userId, Integer status) {
        Page<BorrowRecord> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<BorrowRecord> wrapper = new LambdaQueryWrapper<>();
        
        // 用户ID筛选
        if (userId != null && userId > 0) {
            wrapper.eq(BorrowRecord::getUserId, userId);
        }
        
        // 状态筛选
        if (status != null && status > 0) {
            wrapper.eq(BorrowRecord::getStatus, status);
        }
        
        wrapper.orderByDesc(BorrowRecord::getCreateTime);
        return this.page(pageParam, wrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean createBorrowRequest(BorrowRecord borrowRecord) {
        // 生成借用单号
        String recordCode = "BR" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        borrowRecord.setRecordCode(recordCode);
        
        // 设置初始状态为待审批
        borrowRecord.setStatus(1);
        
        return this.save(borrowRecord);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean approveBorrowRequest(Long recordId, Long approverId, Integer status, String comment) {
        BorrowRecord record = this.getById(recordId);
        if (record == null || record.getStatus() != 1) {
            return false;
        }
        
        record.setApproverId(approverId);
        record.setApprovalTime(LocalDateTime.now());
        record.setApprovalComment(comment);
        record.setStatus(status);
        
        // 如果审批通过，更新设备状态为借出
        if (status == 2) {
            record.setBorrowDate(LocalDateTime.now());
            record.setStatus(4); // 设置为已借出
            equipmentService.updateStatus(record.getEquipmentId(), 2); // 设备状态改为借出
        }
        
        return this.updateById(record);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean returnEquipment(Long recordId, Integer returnCondition, String damageDescription) {
        BorrowRecord record = this.getById(recordId);
        if (record == null || record.getStatus() != 4) {
            return false;
        }
        
        record.setActualReturnDate(LocalDateTime.now());
        record.setReturnCondition(returnCondition);
        record.setDamageDescription(damageDescription);
        record.setStatus(5); // 设置为已归还
        
        // 更新设备状态
        // 如果设备损坏严重，设置为维修状态，否则设置为在库状态
        Integer equipmentStatus = returnCondition == 3 ? 3 : 1;
        equipmentService.updateStatus(record.getEquipmentId(), equipmentStatus);
        
        return this.updateById(record);
    }
}

