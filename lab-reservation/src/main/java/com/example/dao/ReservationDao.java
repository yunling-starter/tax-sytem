package com.example.dao;

import com.example.model.Reservation;
import com.example.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReservationDao {

    public List<Reservation> findAll() throws SQLException {
        List<Reservation> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT id, equipment_id, equipment_name, user_name, reserve_time, purpose, create_time "
                    + "FROM t_reservation ORDER BY reserve_time DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Reservation r = new Reservation();
                r.setId(rs.getLong("id"));
                r.setEquipmentId(rs.getLong("equipment_id"));
                r.setEquipmentName(rs.getString("equipment_name"));
                r.setUserName(rs.getString("user_name"));
                r.setReserveTime(rs.getTimestamp("reserve_time"));
                r.setPurpose(rs.getString("purpose"));
                r.setCreateTime(rs.getTimestamp("create_time"));
                list.add(r);
            }
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    public void insert(Reservation r) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO t_reservation(equipment_id, equipment_name, user_name, reserve_time, purpose) "
                    + "VALUES (?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, r.getEquipmentId());
            pstmt.setString(2, r.getEquipmentName());
            pstmt.setString(3, r.getUserName());
            pstmt.setTimestamp(4, r.getReserveTime());
            pstmt.setString(5, r.getPurpose());
            pstmt.executeUpdate();
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }
}
