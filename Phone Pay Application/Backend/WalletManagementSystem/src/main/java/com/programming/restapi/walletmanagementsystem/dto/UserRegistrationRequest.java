package com.programming.restapi.walletmanagementsystem.dto;

public class UserRegistrationRequest {

    private String name;
    private String phone;
    private String upiId;
    private String pin;

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getUpiId() {
        return upiId;
    }

    public String getPin() {
        return pin;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }
}