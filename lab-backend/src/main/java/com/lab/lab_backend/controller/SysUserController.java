package com.lab.lab_backend.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lab.lab_backend.entity.SysUser;
import com.lab.lab_backend.service.SysUserService;
import com.lab.lab_backend.util.JsonData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户管理控制器
 */
@Tag(name = "用户管理", description = "用户相关接口")
@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class SysUserController {

    @Autowired
    private SysUserService sysUserService;

    /**
     * 用户登录
     */
    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public JsonData login(@RequestBody Map<String, String> loginInfo) {
        String username = loginInfo.get("username");
        String password = loginInfo.get("password");
        
        SysUser user = sysUserService.login(username, password);
        if (user != null) {
            // 清空密码字段
            user.setPassword(null);
            return JsonData.buildSuccess(user);
        }
        return JsonData.buildError("用户名或密码错误");
    }

    /**
     * 用户注册
     */
    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public JsonData register(@RequestBody SysUser user) {
        boolean success = sysUserService.register(user);
        if (success) {
            return JsonData.buildSuccess("注册成功");
        }
        return JsonData.buildError("注册失败，用户名已存在");
    }

    /**
     * 获取用户列表（分页）
     */
    @Operation(summary = "获取用户列表")
    @GetMapping("/list")
    public JsonData getUserList(@RequestParam(defaultValue = "1") Integer page,
                                 @RequestParam(defaultValue = "10") Integer size,
                                 @RequestParam(required = false) String keyword) {
        Page<SysUser> userPage = sysUserService.getUserPage(page, size, keyword);
        // 清空密码字段
        userPage.getRecords().forEach(user -> user.setPassword(null));
        return JsonData.buildSuccess(userPage);
    }

    /**
     * 根据ID获取用户信息
     */
    @Operation(summary = "获取用户详情")
    @GetMapping("/{id}")
    public JsonData getUserById(@PathVariable Long id) {
        SysUser user = sysUserService.getById(id);
        if (user != null) {
            user.setPassword(null);
            return JsonData.buildSuccess(user);
        }
        return JsonData.buildError("用户不存在");
    }

    /**
     * 添加用户
     */
    @Operation(summary = "添加用户")
    @PostMapping("/add")
    public JsonData addUser(@RequestBody SysUser user) {
        boolean success = sysUserService.save(user);
        if (success) {
            return JsonData.buildSuccess("添加成功");
        }
        return JsonData.buildError("添加失败");
    }

    /**
     * 更新用户信息
     */
    @Operation(summary = "更新用户信息")
    @PutMapping("/update")
    public JsonData updateUser(@RequestBody SysUser user) {
        boolean success = sysUserService.updateById(user);
        if (success) {
            return JsonData.buildSuccess("更新成功");
        }
        return JsonData.buildError("更新失败");
    }

    /**
     * 删除用户
     */
    @Operation(summary = "删除用户")
    @DeleteMapping("/delete/{id}")
    public JsonData deleteUser(@PathVariable Long id) {
        boolean success = sysUserService.removeById(id);
        if (success) {
            return JsonData.buildSuccess("删除成功");
        }
        return JsonData.buildError("删除失败");
    }

    /**
     * 修改密码
     */
    @Operation(summary = "修改密码")
    @PutMapping("/changePassword")
    public JsonData changePassword(@RequestBody Map<String, String> passwordInfo) {
        Long userId = Long.parseLong(passwordInfo.get("userId"));
        String oldPassword = passwordInfo.get("oldPassword");
        String newPassword = passwordInfo.get("newPassword");
        
        boolean success = sysUserService.changePassword(userId, oldPassword, newPassword);
        if (success) {
            return JsonData.buildSuccess("密码修改成功");
        }
        return JsonData.buildError("密码修改失败，请检查原密码是否正确");
    }
}

