package com.programming.restapi.walletmanagementsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String phone;

    @Column(unique = true)
    private String upiId;

    private String pin;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Wallet wallet;

    public Long getId() {
        return id;
    }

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

    public Wallet getWallet() {
        return wallet;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }
}