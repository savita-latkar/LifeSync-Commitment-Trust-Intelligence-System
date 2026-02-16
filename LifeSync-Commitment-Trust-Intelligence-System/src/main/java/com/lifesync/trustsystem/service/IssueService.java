package com.lifesync.trustsystem.service;

import com.lifesync.trustsystem.Repository.IssueRepository;
import com.lifesync.trustsystem.entity.Issue;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IssueService {
    private final IssueRepository repo;

    public IssueService(IssueRepository repo) {
        this.repo = repo;
    }

    public List<Issue> findAll() {
        return repo.findAll();
    }

    public void save(Issue issue) {
        repo.save(issue);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
    
}
