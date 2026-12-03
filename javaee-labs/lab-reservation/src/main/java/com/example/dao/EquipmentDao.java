package com.example.dao;

import com.example.model.Equipment;
import com.example.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 设备 DAO。查询方法自带连接；需要与预约写入共享事务时，
 * 由 Service 传入同一个 Connection。
 */
public class EquipmentDao {

    public List<Equipment> findAll() throws SQLException {
        try (Connection conn = DBUtil.getConnection()) {
            return findAll(conn);
        }
    }

    public List<Equipment> findAll(Connection conn) throws SQLException {
        List<Equipment> list = new ArrayList<>();
        String sql = "SELECT id, name, location, status FROM t_equipment ORDER BY id";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public Equipment findById(Long id) throws SQLException {
        try (Connection conn = DBUtil.getConnection()) {
            return findById(conn, id);
        }
    }

    public Equipment findById(Connection conn, Long id) throws SQLException {
        String sql = "SELECT id, name, location, status FROM t_equipment WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public int updateStatus(Long id, String status) throws SQLException {
        try (Connection conn = DBUtil.getConnection()) {
            return updateStatus(conn, id, status);
        }
    }

    public int updateStatus(Connection conn, Long id, String status) throws SQLException {
        String sql = "UPDATE t_equipment SET status = ? WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, status);
            pstmt.setLong(2, id);
            return pstmt.executeUpdate();
        }
    }

    private Equipment map(ResultSet rs) throws SQLException {
        Equipment e = new Equipment();
        e.setId(rs.getLong("id"));
        e.setName(rs.getString("name"));
        e.setLocation(rs.getString("location"));
        e.setStatus(rs.getString("status"));
        return e;
    }
}
