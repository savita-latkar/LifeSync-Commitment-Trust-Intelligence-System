package com.lifesync.trustsystem.entity;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "trust_history")
public class TrustHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;
    private String reason;
    private int scoreChange;
    private LocalDate actionDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // ✅ ADD THESE GETTERS (THIS IS THE FIX)

    public Long getId() {
        return id;
    }

    public String getAction() {
        return action;
    }

    public String getReason() {
        return reason;
    }

    public int getScoreChange() {
        return scoreChange;
    }

    public LocalDate getActionDate() {
        return actionDate;
    }

    public User getUser() {
        return user;
    }

    // existing setters (keep them)

    public void setAction(String action) {
        this.action = action;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setScoreChange(int scoreChange) {
        this.scoreChange = scoreChange;
    }

    public void setActionDate(LocalDate actionDate) {
        this.actionDate = actionDate;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
