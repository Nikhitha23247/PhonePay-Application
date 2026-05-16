package com.programming.restapi.walletmanagementsystem.controller;

import com.programming.restapi.walletmanagementsystem.dto.*;
import com.programming.restapi.walletmanagementsystem.service.WalletService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private WalletService walletService;

    // REGISTER
    @PostMapping("/register")
    public ApiResponse registerUser(@RequestBody UserRegistrationRequest request){
        return walletService.registerUser(request);
    }

    // LOGIN
    @PostMapping("/login")
    public ApiResponse loginUser(@RequestBody LoginRequest request){
        return walletService.loginUser(request);
    }
}