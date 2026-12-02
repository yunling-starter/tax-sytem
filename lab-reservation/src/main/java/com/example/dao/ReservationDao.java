package com.example.dao;

import com.example.model.Reservation;
import com.example.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 预约 DAO：所有 SQL 均使用 PreparedStatement，资源用 try-with-resources 关闭。
 */
public class ReservationDao {

    private static final String COLUMNS =
            "id, equipment_id, equipment_name, user_name, reserve_time, purpose, create_time";

    public List<Reservation> findAll() throws SQLException {
        try (Connection conn = DBUtil.getConnection()) {
            return findAll(conn);
        }
    }

    public List<Reservation> findAll(Connection conn) throws SQLException {
        List<Reservation> list = new ArrayList<>();
        String sql = "SELECT " + COLUMNS + " FROM t_reservation ORDER BY reserve_time DESC";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public Reservation findById(Connection conn, Long id) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM t_reservation WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public void insert(Connection conn, Reservation r) throws SQLException {
        String sql = "INSERT INTO t_reservation(equipment_id, equipment_name, user_name, reserve_time, purpose) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, r.getEquipmentId());
            pstmt.setString(2, r.getEquipmentName());
            pstmt.setString(3, r.getUserName());
            pstmt.setTimestamp(4, r.getReserveTime());
            pstmt.setString(5, r.getPurpose());
            pstmt.executeUpdate();
        }
    }

    public int delete(Connection conn, Long id) throws SQLException {
        String sql = "DELETE FROM t_reservation WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            return pstmt.executeUpdate();
        }
    }

    private Reservation map(ResultSet rs) throws SQLException {
        Reservation r = new Reservation();
        r.setId(rs.getLong("id"));
        r.setEquipmentId(rs.getLong("equipment_id"));
        r.setEquipmentName(rs.getString("equipment_name"));
        r.setUserName(rs.getString("user_name"));
        r.setReserveTime(rs.getTimestamp("reserve_time"));
        r.setPurpose(rs.getString("purpose"));
        r.setCreateTime(rs.getTimestamp("create_time"));
        return r;
    }
}
