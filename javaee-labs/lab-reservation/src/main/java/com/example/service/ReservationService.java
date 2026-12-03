package com.example.service;

import com.example.dao.EquipmentDao;
import com.example.dao.ReservationDao;
import com.example.model.Equipment;
import com.example.model.Reservation;
import com.example.util.DBUtil;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

/**
 * 预约业务层：负责参数校验、业务规则与事务边界。
 * 规则：设备必须存在且空闲、预约时间必须晚于当前时间、
 * 新增/取消预约与设备状态变更必须在同一事务中完成。
 */
public class ReservationService {
    private final EquipmentDao equipmentDao = new EquipmentDao();
    private final ReservationDao reservationDao = new ReservationDao();

    public List<Reservation> listAll() throws SQLException {
        return reservationDao.findAll();
    }

    public List<Equipment> listEquipments() throws SQLException {
        return equipmentDao.findAll();
    }

    public void add(Reservation r) throws IllegalArgumentException, SQLException {
        if (r.getEquipmentId() == null) {
            throw new IllegalArgumentException("请选择预约设备");
        }
        if (r.getUserName() == null || r.getUserName().trim().isEmpty()) {
            throw new IllegalArgumentException("预约人不能为空");
        }
        if (r.getPurpose() != null && r.getPurpose().length() > 200) {
            throw new IllegalArgumentException("用途说明不能超过 200 个字符");
        }
        if (r.getReserveTime() == null || !r.getReserveTime().after(new Date())) {
            throw new IllegalArgumentException("预约时间必须晚于当前时间");
        }

        try (Connection conn = DBUtil.getConnection()) {
            conn.setAutoCommit(false);
            try {
                Equipment equipment = equipmentDao.findById(conn, r.getEquipmentId());
                if (equipment == null) {
                    throw new IllegalArgumentException("所选设备不存在");
                }
                if ("已预约".equals(equipment.getStatus())) {
                    throw new IllegalArgumentException("该设备已被预约，暂时不可约");
                }
                r.setEquipmentName(equipment.getName());
                r.setUserName(r.getUserName().trim());
                reservationDao.insert(conn, r);
                equipmentDao.updateStatus(conn, equipment.getId(), "已预约");
                conn.commit();
            } catch (RuntimeException | SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void cancel(Long reservationId) throws IllegalArgumentException, SQLException {
        if (reservationId == null) {
            throw new IllegalArgumentException("缺少预约记录 ID");
        }
        try (Connection conn = DBUtil.getConnection()) {
            conn.setAutoCommit(false);
            try {
                Reservation r = reservationDao.findById(conn, reservationId);
                if (r == null) {
                    throw new IllegalArgumentException("预约记录不存在或已被取消");
                }
                if (!r.getReserveTime().after(new Date())) {
                    throw new IllegalArgumentException("只能取消尚未开始的预约");
                }
                reservationDao.delete(conn, reservationId);
                equipmentDao.updateStatus(conn, r.getEquipmentId(), "空闲");
                conn.commit();
            } catch (RuntimeException | SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}
