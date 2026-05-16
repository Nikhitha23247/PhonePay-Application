package com.programming.restapi.walletmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.programming.restapi.walletmanagementsystem.entity.Transaction;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findBySenderUpiOrReceiverUpi(String senderUpi, String receiverUpi);

}