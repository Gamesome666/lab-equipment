package com.lab.lab_backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lab.lab_backend.entity.MissingItem;
import com.lab.lab_backend.mapper.MissingItemMapper;
import com.lab.lab_backend.service.MissingItemService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 缺失物品服务实现类
 */
@Service
public class MissingItemServiceImpl extends ServiceImpl<MissingItemMapper, MissingItem> implements MissingItemService {

    @Override
    public Page<MissingItem> getMissingItemPage(Integer page, Integer size, Long userId, Integer status) {
        Page<MissingItem> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<MissingItem> wrapper = new LambdaQueryWrapper<>();
        
        // 用户ID筛选
        if (userId != null && userId > 0) {
            wrapper.eq(MissingItem::getUserId, userId);
        }
        
        // 状态筛选
        if (status != null && status > 0) {
            wrapper.eq(MissingItem::getStatus, status);
        }
        
        wrapper.orderByDesc(MissingItem::getCreateTime);
        return this.page(pageParam, wrapper);
    }

    @Override
    public boolean handleMissingItem(Long itemId, Long handlerId, Integer status, String comment) {
        MissingItem item = this.getById(itemId);
        if (item == null || item.getStatus() != 1) {
            return false;
        }
        
        item.setHandlerId(handlerId);
        item.setHandleTime(LocalDateTime.now());
        item.setHandleComment(comment);
        item.setStatus(status);
        
        return this.updateById(item);
    }
}

