package com.lab.lab_backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lab.lab_backend.entity.SysRole;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色Mapper接口
 */
@Mapper
public interface SysRoleMapper extends BaseMapper<SysRole> {
    
}

