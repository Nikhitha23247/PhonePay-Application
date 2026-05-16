package com.programming.restapi.walletmanagementsystem.controller;

import com.programming.restapi.walletmanagementsystem.dto.*;
import com.programming.restapi.walletmanagementsystem.service.WalletService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallet")
@CrossOrigin(origins = "*")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/add-money")
    public ApiResponse addMoney(@RequestBody AddMoneyRequest request){
        return walletService.addMoney(request);
    }

    @GetMapping("/balance/{upiId}")
    public ApiResponse getBalance(@PathVariable String upiId){
        return walletService.getWalletBalance(upiId);
    }

    @PostMapping("/send")
    public ApiResponse sendMoney(@RequestBody SendMoneyRequest request){
        return walletService.sendMoney(request);
    }

    @GetMapping("/transactions/{upiId}")
    public ApiResponse getTransactions(@PathVariable String upiId){
        return walletService.getTransactions(upiId);
    }
}