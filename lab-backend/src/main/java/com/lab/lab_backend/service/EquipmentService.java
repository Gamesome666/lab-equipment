package com.lab.lab_backend.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.lab.lab_backend.entity.Equipment;

/**
 * 设备服务接口
 */
public interface EquipmentService extends IService<Equipment> {

    /**
     * 分页查询设备列表
     * @param page 页码
     * @param size 每页大小
     * @param keyword 关键词
     * @param categoryId 分类ID
     * @param status 状态
     * @return 设备列表
     */
    Page<Equipment> getEquipmentPage(Integer page, Integer size, String keyword, Long categoryId, Integer status);

    /**
     * 根据设备编号查询设备
     * @param equipmentCode 设备编号
     * @return 设备信息
     */
    Equipment getByEquipmentCode(String equipmentCode);

    /**
     * 更新设备状态
     * @param equipmentId 设备ID
     * @param status 状态
     * @return 更新结果
     */
    boolean updateStatus(Long equipmentId, Integer status);
}

