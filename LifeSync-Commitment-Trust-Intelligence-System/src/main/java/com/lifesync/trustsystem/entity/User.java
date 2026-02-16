package com.lifesync.trustsystem.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int trustScore = 100;

    // 🔥 mappedBy MUST match Issue.assignedTo
    @OneToMany(mappedBy = "assignedTo")
    private List<Issue> assignedIssues;

    // ===== getters & setters =====

    public Long getId() {
        return id;
    }

    public int getTrustScore() {
        return trustScore;
    }

    public void setTrustScore(int trustScore) {
        this.trustScore = trustScore;
    }
}
