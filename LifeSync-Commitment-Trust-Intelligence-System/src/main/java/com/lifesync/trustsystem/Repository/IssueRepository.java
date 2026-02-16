package com.lifesync.trustsystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifesync.trustsystem.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    // ✅ CORRECT Spring Data syntax
    List<Issue> findByReportedBy_Id(Long id);
}
