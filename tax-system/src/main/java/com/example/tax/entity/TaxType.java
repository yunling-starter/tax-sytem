package com.example.tax.entity;

import java.math.BigDecimal;

/** 税种认定配置 */
public class TaxType {
    private Integer id;
    private String typeName;
    private String cycle;
    private Integer deadlineDay;
    private BigDecimal taxRate;
    private String remark;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }
    public String getCycle() { return cycle; }
    public void setCycle(String cycle) { this.cycle = cycle; }
    public Integer getDeadlineDay() { return deadlineDay; }
    public void setDeadlineDay(Integer deadlineDay) { this.deadlineDay = deadlineDay; }
    public BigDecimal getTaxRate() { return taxRate; }
    public void setTaxRate(BigDecimal taxRate) { this.taxRate = taxRate; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
