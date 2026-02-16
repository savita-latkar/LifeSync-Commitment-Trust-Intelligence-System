package com.lifesync.trustsystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifesync.trustsystem.entity.TrustHistory;

public interface TrustHistoryRepository extends JpaRepository<TrustHistory, Long> {

    // ✅ CORRECT Spring Data JPA method
    List<TrustHistory> findByUser_Id(Long userId);
}
