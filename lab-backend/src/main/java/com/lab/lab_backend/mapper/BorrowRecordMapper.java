package com.lab.lab_backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lab.lab_backend.entity.BorrowRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 借用记录Mapper接口
 */
@Mapper
public interface BorrowRecordMapper extends BaseMapper<BorrowRecord> {
    
}

