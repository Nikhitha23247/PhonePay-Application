package com.programming.restapi.walletmanagementsystem.dto;

public class WalletResponse {
    private String upiId;
    private double balance;

    public String getUpiId() { return upiId; }
    public void setUpiId(String upiId) { this.upiId = upiId; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}