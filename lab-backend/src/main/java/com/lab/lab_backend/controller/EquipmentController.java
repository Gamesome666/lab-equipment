package com.lab.lab_backend.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lab.lab_backend.entity.Equipment;
import com.lab.lab_backend.service.EquipmentService;
import com.lab.lab_backend.util.JsonData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 设备管理控制器
 */
@Tag(name = "设备管理", description = "设备相关接口")
@RestController
@RequestMapping("/api/equipment")
@CrossOrigin
public class EquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    /**
     * 获取设备列表（分页）
     */
    @Operation(summary = "获取设备列表")
    @GetMapping("/list")
    public JsonData getEquipmentList(@RequestParam(defaultValue = "1") Integer page,
                                      @RequestParam(defaultValue = "10") Integer size,
                                      @RequestParam(required = false) String keyword,
                                      @RequestParam(required = false) Long categoryId,
                                      @RequestParam(required = false) Integer status) {
        Page<Equipment> equipmentPage = equipmentService.getEquipmentPage(page, size, keyword, categoryId, status);
        return JsonData.buildSuccess(equipmentPage);
    }

    /**
     * 根据ID获取设备详情
     */
    @Operation(summary = "获取设备详情")
    @GetMapping("/{id}")
    public JsonData getEquipmentById(@PathVariable Long id) {
        Equipment equipment = equipmentService.getById(id);
        if (equipment != null) {
            return JsonData.buildSuccess(equipment);
        }
        return JsonData.buildError("设备不存在");
    }

    /**
     * 根据设备编号获取设备详情
     */
    @Operation(summary = "根据设备编号获取设备详情")
    @GetMapping("/code/{equipmentCode}")
    public JsonData getByEquipmentCode(@PathVariable String equipmentCode) {
        Equipment equipment = equipmentService.getByEquipmentCode(equipmentCode);
        if (equipment != null) {
            return JsonData.buildSuccess(equipment);
        }
        return JsonData.buildError("设备不存在");
    }

    /**
     * 添加设备
     */
    @Operation(summary = "添加设备")
    @PostMapping("/add")
    public JsonData addEquipment(@RequestBody Equipment equipment) {
        // 检查设备编号是否已存在
        Equipment existEquipment = equipmentService.getByEquipmentCode(equipment.getEquipmentCode());
        if (existEquipment != null) {
            return JsonData.buildError("设备编号已存在");
        }
        
        // 设置默认状态为在库
        if (equipment.getStatus() == null) {
            equipment.setStatus(1);
        }
        
        boolean success = equipmentService.save(equipment);
        if (success) {
            return JsonData.buildSuccess("添加成功");
        }
        return JsonData.buildError("添加失败");
    }

    /**
     * 更新设备信息
     */
    @Operation(summary = "更新设备信息")
    @PutMapping("/update")
    public JsonData updateEquipment(@RequestBody Equipment equipment) {
        boolean success = equipmentService.updateById(equipment);
        if (success) {
            return JsonData.buildSuccess("更新成功");
        }
        return JsonData.buildError("更新失败");
    }

    /**
     * 删除设备
     */
    @Operation(summary = "删除设备")
    @DeleteMapping("/delete/{id}")
    public JsonData deleteEquipment(@PathVariable Long id) {
        boolean success = equipmentService.removeById(id);
        if (success) {
            return JsonData.buildSuccess("删除成功");
        }
        return JsonData.buildError("删除失败");
    }

    /**
     * 更新设备状态
     */
    @Operation(summary = "更新设备状态")
    @PutMapping("/updateStatus/{id}/{status}")
    public JsonData updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        boolean success = equipmentService.updateStatus(id, status);
        if (success) {
            return JsonData.buildSuccess("状态更新成功");
        }
        return JsonData.buildError("状态更新失败");
    }
}

