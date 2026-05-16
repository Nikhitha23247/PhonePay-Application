package com.programming.restapi.walletmanagementsystem.entity;

import jakarta.persistence.*;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String senderUpi;
    private String receiverUpi;
    private double amount;
    private String type;

    public Long getId() {
        return id;
    }

    public String getSenderUpi() {
        return senderUpi;
    }

    public String getReceiverUpi() {
        return receiverUpi;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public void setSenderUpi(String senderUpi) {
        this.senderUpi = senderUpi;
    }

    public void setReceiverUpi(String receiverUpi) {
        this.receiverUpi = receiverUpi;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setType(String type) {
        this.type = type;
    }
}