package com.lab.lab_backend.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lab.lab_backend.entity.BorrowRecord;
import com.lab.lab_backend.service.BorrowRecordService;
import com.lab.lab_backend.util.JsonData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 借用记录管理控制器
 */
@Tag(name = "借用管理", description = "借用记录相关接口")
@RestController
@RequestMapping("/api/borrow")
@CrossOrigin
public class BorrowRecordController {

    @Autowired
    private BorrowRecordService borrowRecordService;

    /**
     * 获取借用记录列表（分页）
     */
    @Operation(summary = "获取借用记录列表")
    @GetMapping("/list")
    public JsonData getBorrowList(@RequestParam(defaultValue = "1") Integer page,
                                   @RequestParam(defaultValue = "10") Integer size,
                                   @RequestParam(required = false) Long userId,
                                   @RequestParam(required = false) Integer status) {
        Page<BorrowRecord> borrowPage = borrowRecordService.getBorrowPage(page, size, userId, status);
        return JsonData.buildSuccess(borrowPage);
    }

    /**
     * 根据ID获取借用记录详情
     */
    @Operation(summary = "获取借用记录详情")
    @GetMapping("/{id}")
    public JsonData getBorrowById(@PathVariable Long id) {
        BorrowRecord borrowRecord = borrowRecordService.getById(id);
        if (borrowRecord != null) {
            return JsonData.buildSuccess(borrowRecord);
        }
        return JsonData.buildError("借用记录不存在");
    }

    /**
     * 创建借用申请
     */
    @Operation(summary = "创建借用申请")
    @PostMapping("/create")
    public JsonData createBorrowRequest(@RequestBody BorrowRecord borrowRecord) {
        boolean success = borrowRecordService.createBorrowRequest(borrowRecord);
        if (success) {
            return JsonData.buildSuccess("借用申请提交成功");
        }
        return JsonData.buildError("借用申请提交失败");
    }

    /**
     * 审批借用申请
     */
    @Operation(summary = "审批借用申请")
    @PutMapping("/approve")
    public JsonData approveBorrowRequest(@RequestBody Map<String, Object> approveInfo) {
        Long recordId = Long.parseLong(approveInfo.get("recordId").toString());
        Long approverId = Long.parseLong(approveInfo.get("approverId").toString());
        Integer status = Integer.parseInt(approveInfo.get("status").toString());
        String comment = (String) approveInfo.get("comment");
        
        boolean success = borrowRecordService.approveBorrowRequest(recordId, approverId, status, comment);
        if (success) {
            return JsonData.buildSuccess("审批成功");
        }
        return JsonData.buildError("审批失败");
    }

    /**
     * 设备归还
     */
    @Operation(summary = "设备归还")
    @PutMapping("/return")
    public JsonData returnEquipment(@RequestBody Map<String, Object> returnInfo) {
        Long recordId = Long.parseLong(returnInfo.get("recordId").toString());
        Integer returnCondition = Integer.parseInt(returnInfo.get("returnCondition").toString());
        String damageDescription = (String) returnInfo.get("damageDescription");
        
        boolean success = borrowRecordService.returnEquipment(recordId, returnCondition, damageDescription);
        if (success) {
            return JsonData.buildSuccess("归还成功");
        }
        return JsonData.buildError("归还失败");
    }

    /**
     * 删除借用记录
     */
    @Operation(summary = "删除借用记录")
    @DeleteMapping("/delete/{id}")
    public JsonData deleteBorrowRecord(@PathVariable Long id) {
        boolean success = borrowRecordService.removeById(id);
        if (success) {
            return JsonData.buildSuccess("删除成功");
        }
        return JsonData.buildError("删除失败");
    }
}

