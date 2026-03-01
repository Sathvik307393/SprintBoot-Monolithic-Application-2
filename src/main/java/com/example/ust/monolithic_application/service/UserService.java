package com.example.ust.monolithic_application.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.ust.monolithic_application.entity.User;
import com.example.ust.monolithic_application.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}