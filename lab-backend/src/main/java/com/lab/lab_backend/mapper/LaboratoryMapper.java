package com.lab.lab_backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lab.lab_backend.entity.Laboratory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 实验室Mapper接口
 */
@Mapper
public interface LaboratoryMapper extends BaseMapper<Laboratory> {
    
}

