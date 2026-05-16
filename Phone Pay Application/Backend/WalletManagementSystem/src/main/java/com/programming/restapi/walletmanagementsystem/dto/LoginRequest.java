package com.programming.restapi.walletmanagementsystem.dto;

public class LoginRequest {

    private String phone;
    private String pin;

    public String getPhone() {
        return phone;
    }

    public String getPin() {
        return pin;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }
}