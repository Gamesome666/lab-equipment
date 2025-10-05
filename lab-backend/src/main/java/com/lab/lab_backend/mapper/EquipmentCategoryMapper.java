package com.lab.lab_backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lab.lab_backend.entity.EquipmentCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 设备分类Mapper接口
 */
@Mapper
public interface EquipmentCategoryMapper extends BaseMapper<EquipmentCategory> {
    
}

