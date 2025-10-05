package com.lab.lab_backend.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.lab.lab_backend.entity.MissingItem;

/**
 * 缺失物品服务接口
 */
public interface MissingItemService extends IService<MissingItem> {

    /**
     * 分页查询缺失物品列表
     * @param page 页码
     * @param size 每页大小
     * @param userId 用户ID（可选）
     * @param status 状态
     * @return 缺失物品列表
     */
    Page<MissingItem> getMissingItemPage(Integer page, Integer size, Long userId, Integer status);

    /**
     * 处理缺失物品
     * @param itemId 物品ID
     * @param handlerId 处理人ID
     * @param status 处理状态（2-已采购，3-已驳回）
     * @param comment 处理意见
     * @return 处理结果
     */
    boolean handleMissingItem(Long itemId, Long handlerId, Integer status, String comment);
}

