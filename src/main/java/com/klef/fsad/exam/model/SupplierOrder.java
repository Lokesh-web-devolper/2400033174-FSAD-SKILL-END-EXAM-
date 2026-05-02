package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Date;

@Entity
public class SupplierOrder 
{
    @Id
    private Long supplierOrderId;   // MUST be manually provided

    private String name;
    private Date orderDate;
    private String status;
    private double amount;

    public SupplierOrder() {}

    public SupplierOrder(Long supplierOrderId, String name, Date orderDate, String status, double amount) {
        this.supplierOrderId = supplierOrderId;
        this.name = name;
        this.orderDate = orderDate;
        this.status = status;
        this.amount = amount;
    }

    public Long getSupplierOrderId() { return supplierOrderId; }
    public void setSupplierOrderId(Long supplierOrderId) { this.supplierOrderId = supplierOrderId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}