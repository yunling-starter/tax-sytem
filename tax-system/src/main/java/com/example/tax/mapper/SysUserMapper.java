package com.example.tax.mapper;

import com.example.tax.entity.SysUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface SysUserMapper {
    SysUser findByUsername(@Param("username") String username);
    List<SysUser> listAll();
    int insert(SysUser user);
    int update(SysUser user);
    int deleteById(@Param("id") Long id);
    SysUser findById(@Param("id") Long id);
    int updatePassword(@Param("id") Long id, @Param("password") String password);
}
