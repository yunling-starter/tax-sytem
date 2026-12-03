package com.example.tax.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 税务申报记录
 */
public class TaxDeclare {
    private Long id;
    private Long taxpayerId;
    private String declareType;
    private String period;
    private BigDecimal shouldTax;
    private BigDecimal paidTax;
    private String status;
    private String operator;
    private String remark;
    private Date createTime;

    // 联表查询用: 纳税人名称
    private String taxpayerName;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getTaxpayerId() { return taxpayerId; }
    public void setTaxpayerId(Long taxpayerId) { this.taxpayerId = taxpayerId; }
    public String getDeclareType() { return declareType; }
    public void setDeclareType(String declareType) { this.declareType = declareType; }
    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }
    public BigDecimal getShouldTax() { return shouldTax; }
    public void setShouldTax(BigDecimal shouldTax) { this.shouldTax = shouldTax; }
    public BigDecimal getPaidTax() { return paidTax; }
    public void setPaidTax(BigDecimal paidTax) { this.paidTax = paidTax; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public String getTaxpayerName() { return taxpayerName; }
    public void setTaxpayerName(String taxpayerName) { this.taxpayerName = taxpayerName; }
}
