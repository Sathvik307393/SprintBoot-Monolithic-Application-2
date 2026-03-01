package com.example.ust.monolithic_application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ust.monolithic_application.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}