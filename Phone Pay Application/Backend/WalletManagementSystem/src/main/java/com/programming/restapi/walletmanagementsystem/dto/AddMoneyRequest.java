package com.programming.restapi.walletmanagementsystem.dto;

public class AddMoneyRequest {

    private String upiId;
    private double amount;

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}