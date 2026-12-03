package com.example.tax.mapper;

import com.example.tax.entity.TaxDeclare;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface TaxDeclareMapper {
    List<TaxDeclare> query(@Param("taxpayerName") String taxpayerName,
                           @Param("declareType") String declareType,
                           @Param("status") String status);
    TaxDeclare findById(@Param("id") Long id);
    int insert(TaxDeclare declare);
    int update(TaxDeclare declare);
    int deleteById(@Param("id") Long id);

    /** 首页统计: 总数、待申报数、应纳税额合计、已缴税额合计 */
    Map<String,Object> summary();

    /** 按税种统计数量(饼图) */
    List<Map<String,Object>> countByType();

    /** 按状态统计数量 */
    List<Map<String,Object>> countByStatus();

    /** 状态流转 */
    int updateStatus(@Param("id") Long id, @Param("status") String status);
}
