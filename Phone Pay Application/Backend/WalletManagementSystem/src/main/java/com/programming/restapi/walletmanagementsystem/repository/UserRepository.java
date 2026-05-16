package com.programming.restapi.walletmanagementsystem.repository;

import com.programming.restapi.walletmanagementsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUpiId(String upiId);

    Optional<User> findByPhone(String phone);

}