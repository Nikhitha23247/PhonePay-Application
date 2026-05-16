package com.programming.restapi.walletmanagementsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.programming.restapi.walletmanagementsystem.dto.*;
import com.programming.restapi.walletmanagementsystem.entity.*;
import com.programming.restapi.walletmanagementsystem.repository.*;

import java.util.List;

@Service
public class WalletService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // REGISTER USER
    public ApiResponse registerUser(UserRegistrationRequest request){

        if(userRepository.findByPhone(request.getPhone()).isPresent()){
            return new ApiResponse("Phone already registered", null);
        }

        User user = new User();
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setUpiId(request.getUpiId());
        user.setPin(request.getPin());

        userRepository.save(user);

        Wallet wallet = new Wallet();
        wallet.setUser(user);
        wallet.setBalance(0);

        walletRepository.save(wallet);

        return new ApiResponse("User Registered Successfully", null);
    }

    // LOGIN USER
    public ApiResponse loginUser(LoginRequest request){

        User user = userRepository.findByPhone(request.getPhone()).orElse(null);

        if(user == null){
            return new ApiResponse("User not found", null);
        }

        if(!user.getPin().equals(request.getPin())){
            return new ApiResponse("Invalid PIN", null);
        }

        return new ApiResponse("Login Successful", null);
    }

    // ADD MONEY
    public ApiResponse addMoney(AddMoneyRequest request){

        Wallet wallet = walletRepository.findByUserUpiId(request.getUpiId());

        if(wallet == null){
            return new ApiResponse("Wallet not found", null);
        }

        wallet.setBalance(wallet.getBalance() + request.getAmount());
        walletRepository.save(wallet);

        Transaction transaction = new Transaction();
        transaction.setSenderUpi("SELF");
        transaction.setReceiverUpi(request.getUpiId());
        transaction.setAmount(request.getAmount());
        transaction.setType("ADD");

        transactionRepository.save(transaction);

        return new ApiResponse("Money Added Successfully", wallet.getBalance());
    }

    // CHECK BALANCE
    public ApiResponse getWalletBalance(String upiId){

        Wallet wallet = walletRepository.findByUserUpiId(upiId);

        if(wallet == null){
            return new ApiResponse("Wallet not found", null);
        }

        return new ApiResponse("Balance fetched", wallet.getBalance());
    }

    // SEND MONEY
    public ApiResponse sendMoney(SendMoneyRequest request){

        Wallet sender = walletRepository.findByUserUpiId(request.getSenderUpi());
        Wallet receiver = walletRepository.findByUserUpiId(request.getReceiverUpi());

        if(sender == null || receiver == null){
            return new ApiResponse("Invalid UPI", null);
        }

        if(sender.getBalance() < request.getAmount()){
            return new ApiResponse("Insufficient Balance", null);
        }

        sender.setBalance(sender.getBalance() - request.getAmount());
        receiver.setBalance(receiver.getBalance() + request.getAmount());

        walletRepository.save(sender);
        walletRepository.save(receiver);

        Transaction transaction = new Transaction();
        transaction.setSenderUpi(request.getSenderUpi());
        transaction.setReceiverUpi(request.getReceiverUpi());
        transaction.setAmount(request.getAmount());
        transaction.setType("SEND");

        transactionRepository.save(transaction);

        return new ApiResponse("Money Sent Successfully", null);
    }

    // TRANSACTION HISTORY
    public ApiResponse getTransactions(String upiId){

        List<Transaction> transactions =
                transactionRepository.findBySenderUpiOrReceiverUpi(upiId, upiId);

        return new ApiResponse("Transaction list", transactions);
    }
}