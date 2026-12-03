package com.example.tax.mapper;

import com.example.tax.entity.Taxpayer;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TaxpayerMapper {
    List<Taxpayer> list(@Param("keyword") String keyword);
    Taxpayer findById(@Param("id") Long id);
    int insert(Taxpayer taxpayer);
    int update(Taxpayer taxpayer);
    int deleteById(@Param("id") Long id);
}
