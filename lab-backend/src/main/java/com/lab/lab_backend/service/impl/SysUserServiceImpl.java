package com.lab.lab_backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lab.lab_backend.entity.SysUser;
import com.lab.lab_backend.mapper.SysUserMapper;
import com.lab.lab_backend.service.SysUserService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 用户服务实现类
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Override
    public SysUser login(String username, String password) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username)
                .eq(SysUser::getPassword, password)
                .eq(SysUser::getStatus, 1);
        return this.getOne(wrapper);
    }

    @Override
    public boolean register(SysUser user) {
        // 检查用户名是否已存在
        SysUser existUser = getUserByUsername(user.getUsername());
        if (existUser != null) {
            return false;
        }
        // 设置默认角色为借用人(roleId=2)
        if (user.getRoleId() == null) {
            user.setRoleId(2L);
        }
        // 设置默认状态为启用
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        return this.save(user);
    }

    @Override
    public SysUser getUserByUsername(String username) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        return this.getOne(wrapper);
    }

    @Override
    public Page<SysUser> getUserPage(Integer page, Integer size, String keyword) {
        Page<SysUser> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(SysUser::getUsername, keyword)
                    .or()
                    .like(SysUser::getRealName, keyword)
                    .or()
                    .like(SysUser::getStudentNumber, keyword);
        }
        wrapper.orderByDesc(SysUser::getCreateTime);
        return this.page(pageParam, wrapper);
    }

    @Override
    public boolean changePassword(Long userId, String oldPassword, String newPassword) {
        SysUser user = this.getById(userId);
        if (user == null || !user.getPassword().equals(oldPassword)) {
            return false;
        }
        user.setPassword(newPassword);
        return this.updateById(user);
    }
}

