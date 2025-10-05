package com.lab.lab_backend.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lab.lab_backend.entity.MissingItem;
import com.lab.lab_backend.service.MissingItemService;
import com.lab.lab_backend.util.JsonData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 缺失物品管理控制器
 */
@Tag(name = "缺失物品管理", description = "缺失物品相关接口")
@RestController
@RequestMapping("/api/missing")
@CrossOrigin
public class MissingItemController {

    @Autowired
    private MissingItemService missingItemService;

    /**
     * 获取缺失物品列表（分页）
     */
    @Operation(summary = "获取缺失物品列表")
    @GetMapping("/list")
    public JsonData getMissingItemList(@RequestParam(defaultValue = "1") Integer page,
                                        @RequestParam(defaultValue = "10") Integer size,
                                        @RequestParam(required = false) Long userId,
                                        @RequestParam(required = false) Integer status) {
        Page<MissingItem> missingItemPage = missingItemService.getMissingItemPage(page, size, userId, status);
        return JsonData.buildSuccess(missingItemPage);
    }

    /**
     * 根据ID获取缺失物品详情
     */
    @Operation(summary = "获取缺失物品详情")
    @GetMapping("/{id}")
    public JsonData getMissingItemById(@PathVariable Long id) {
        MissingItem missingItem = missingItemService.getById(id);
        if (missingItem != null) {
            return JsonData.buildSuccess(missingItem);
        }
        return JsonData.buildError("缺失物品记录不存在");
    }

    /**
     * 添加缺失物品记录
     */
    @Operation(summary = "添加缺失物品记录")
    @PostMapping("/add")
    public JsonData addMissingItem(@RequestBody MissingItem missingItem) {
        // 设置默认状态为待处理
        if (missingItem.getStatus() == null) {
            missingItem.setStatus(1);
        }
        
        boolean success = missingItemService.save(missingItem);
        if (success) {
            return JsonData.buildSuccess("添加成功");
        }
        return JsonData.buildError("添加失败");
    }

    /**
     * 处理缺失物品
     */
    @Operation(summary = "处理缺失物品")
    @PutMapping("/handle")
    public JsonData handleMissingItem(@RequestBody Map<String, Object> handleInfo) {
        Long itemId = Long.parseLong(handleInfo.get("itemId").toString());
        Long handlerId = Long.parseLong(handleInfo.get("handlerId").toString());
        Integer status = Integer.parseInt(handleInfo.get("status").toString());
        String comment = (String) handleInfo.get("comment");
        
        boolean success = missingItemService.handleMissingItem(itemId, handlerId, status, comment);
        if (success) {
            return JsonData.buildSuccess("处理成功");
        }
        return JsonData.buildError("处理失败");
    }

    /**
     * 删除缺失物品记录
     */
    @Operation(summary = "删除缺失物品记录")
    @DeleteMapping("/delete/{id}")
    public JsonData deleteMissingItem(@PathVariable Long id) {
        boolean success = missingItemService.removeById(id);
        if (success) {
            return JsonData.buildSuccess("删除成功");
        }
        return JsonData.buildError("删除失败");
    }
}

