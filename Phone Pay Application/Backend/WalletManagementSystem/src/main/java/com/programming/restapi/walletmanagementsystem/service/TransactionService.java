package com.programming.restapi.walletmanagementsystem.service;
import com.programming.restapi.walletmanagementsystem.repository.UserRepository;
import com.programming.restapi.walletmanagementsystem.dto.ApiResponse;
import com.programming.restapi.walletmanagementsystem.entity.User;
import com.programming.restapi.walletmanagementsystem.entity.Wallet;
import com.programming.restapi.walletmanagementsystem.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final UserRepository userRepository;

    public TransactionService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ApiResponse addMoney(String upiId, double amount) {

        User user = userRepository.findByUpiId(upiId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Wallet wallet = user.getWallet();
        wallet.setBalance(wallet.getBalance() + amount);

        userRepository.save(user);

        return new ApiResponse("Money added successfully", wallet.getBalance());
    }

    public ApiResponse sendMoney(String senderUpiId, String receiverUpiId, double amount) {

        User sender = userRepository.findByUpiId(senderUpiId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        User receiver = userRepository.findByUpiId(receiverUpiId)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        Wallet senderWallet = sender.getWallet();
        Wallet receiverWallet = receiver.getWallet();

        if(senderWallet.getBalance() < amount){
            return new ApiResponse("Insufficient Balance", null);
        }

        senderWallet.setBalance(senderWallet.getBalance() - amount);
        receiverWallet.setBalance(receiverWallet.getBalance() + amount);

        userRepository.save(sender);
        userRepository.save(receiver);

        return new ApiResponse("Money transferred successfully", null);
    }
}