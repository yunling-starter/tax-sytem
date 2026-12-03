package com.example.tax.mapper;

import com.example.tax.entity.TaxType;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface TaxTypeMapper {
    List<TaxType> listAll();
    TaxType findById(@Param("id") Integer id);
    int insert(TaxType type);
    int update(TaxType type);
    int deleteById(@Param("id") Integer id);
}
