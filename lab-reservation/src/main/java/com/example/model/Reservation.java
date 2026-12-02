package com.example.model;

import java.sql.Timestamp;

public class Reservation {
    private Long id;
    private Long equipmentId;
    private String equipmentName;
    private String userName;
    private Timestamp reserveTime;
    private String purpose;
    private Timestamp createTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getEquipmentId() { return equipmentId; }
    public void setEquipmentId(Long equipmentId) { this.equipmentId = equipmentId; }
    public String getEquipmentName() { return equipmentName; }
    public void setEquipmentName(String equipmentName) { this.equipmentName = equipmentName; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public Timestamp getReserveTime() { return reserveTime; }
    public void setReserveTime(Timestamp reserveTime) { this.reserveTime = reserveTime; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public Timestamp getCreateTime() { return createTime; }
    public void setCreateTime(Timestamp createTime) { this.createTime = createTime; }
}
