package com.lifesync.trustsystem.service;

import org.springframework.stereotype.Service;

import com.lifesync.trustsystem.Repository.UserRepository;
import com.lifesync.trustsystem.entity.User;

@Service
public class UserService {

    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User save(User user) {
        return userRepo.save(user);
    }
}
