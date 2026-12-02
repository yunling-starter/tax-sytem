package com.example.service;

import com.example.dao.EquipmentDao;
import com.example.dao.ReservationDao;
import com.example.model.Equipment;
import com.example.model.Reservation;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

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
        if (r.getReserveTime() == null || r.getReserveTime().before(new Date())) {
            throw new IllegalArgumentException("预约时间不能早于当前时间");
        }
        Equipment equipment = equipmentDao.findById(r.getEquipmentId());
        if (equipment == null) {
            throw new IllegalArgumentException("所选设备不存在");
        }
        if ("已预约".equals(equipment.getStatus())) {
            throw new IllegalArgumentException("该设备已被预约，暂时不可约");
        }
        r.setEquipmentName(equipment.getName());
        reservationDao.insert(r);
        equipmentDao.updateStatus(equipment.getId(), "已预约");
    }
}
