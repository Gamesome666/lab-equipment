package com.lab.lab_backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lab.lab_backend.entity.MissingItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 缺失物品Mapper接口
 */
@Mapper
public interface MissingItemMapper extends BaseMapper<MissingItem> {
    
}

