package com.lab.lab_backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lab.lab_backend.entity.Equipment;
import com.lab.lab_backend.mapper.EquipmentMapper;
import com.lab.lab_backend.service.EquipmentService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 设备服务实现类
 */
@Service
public class EquipmentServiceImpl extends ServiceImpl<EquipmentMapper, Equipment> implements EquipmentService {

    @Override
    public Page<Equipment> getEquipmentPage(Integer page, Integer size, String keyword, Long categoryId, Integer status) {
        Page<Equipment> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<Equipment> wrapper = new LambdaQueryWrapper<>();
        
        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(Equipment::getEquipmentName, keyword)
                    .or()
                    .like(Equipment::getEquipmentCode, keyword)
                    .or()
                    .like(Equipment::getBrand, keyword)
                    .or()
                    .like(Equipment::getModel, keyword));
        }
        
        // 分类筛选
        if (categoryId != null && categoryId > 0) {
            wrapper.eq(Equipment::getCategoryId, categoryId);
        }
        
        // 状态筛选
        if (status != null && status > 0) {
            wrapper.eq(Equipment::getStatus, status);
        }
        
        wrapper.orderByDesc(Equipment::getCreateTime);
        return this.page(pageParam, wrapper);
    }

    @Override
    public Equipment getByEquipmentCode(String equipmentCode) {
        LambdaQueryWrapper<Equipment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Equipment::getEquipmentCode, equipmentCode);
        return this.getOne(wrapper);
    }

    @Override
    public boolean updateStatus(Long equipmentId, Integer status) {
        Equipment equipment = this.getById(equipmentId);
        if (equipment == null) {
            return false;
        }
        equipment.setStatus(status);
        return this.updateById(equipment);
    }
}

