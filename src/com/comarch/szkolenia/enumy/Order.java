package com.comarch.szkolenia.enumy;

public class Order {
    private int id;
    private String customerName;
    private Status status;

    public Order(int id, String customerName, Status status) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public enum Status {
        NEW,
        PAID,
        SHIPPED,
        DELIVERED,
        CANCELLED
    }
}
