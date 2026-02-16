package com.lifesync.trustsystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lifesync.trustsystem.Repository.TrustHistoryRepository;
import com.lifesync.trustsystem.Repository.UserRepository;
import com.lifesync.trustsystem.entity.TrustHistory;
import com.lifesync.trustsystem.entity.User;

@Service
public class TrustService {
    private final TrustHistoryRepository repo;
    private final UserRepository userRepo; // add this

    public TrustService(TrustHistoryRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    public List<TrustHistory> findAll() {
        return repo.findAll();
    }

    public List<TrustHistory> findByUser(Long userId) {
        return repo.findByUser_Id(userId);
    }

    public void log(TrustHistory history) {
        repo.save(history);
    }

    // ✅ safe helper to return any user (first one in DB)
    public User getAnyUser() {
        return userRepo.findAll().stream().findFirst().orElse(null);
    }
}

