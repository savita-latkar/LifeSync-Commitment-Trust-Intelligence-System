package com.lifesync.trustsystem.entity;

import java.time.LocalDate;

import com.lifesync.trustsystem.enums.Priority;

import jakarta.persistence.*;
import com.lifesync.trustsystem.enums.IssueStatus;

@Entity
@Table(name = "issues")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private LocalDate deadline;

    @Enumerated(EnumType.STRING)
    private IssueStatus status;
    @Enumerated(EnumType.STRING)
    private Priority priority;


    @Column(length = 1000)
    private String description;
    
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Priority getPriority() {
		return priority;
	}

	public void setPriority(Priority priority) {
		this.priority = priority;
	}

	public void setId(Long id) {
		this.id = id;
	}

	// ✅ IMPORTANT: this field name MUST match mappedBy in User
    @ManyToOne
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

    // ✅ IMPORTANT: used for reportedBy queries
    @ManyToOne
    @JoinColumn(name = "reported_by_id")
    private User reportedBy;

    // ===== getters & setters =====

    public Long getId() {
        return id;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public void setStatus(IssueStatus status) {
        this.status = status;
    }

    public User getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(User assignedTo) {
        this.assignedTo = assignedTo;
    }

    public User getReportedBy() {
        return reportedBy;
    }

    public void setReportedBy(User reportedBy) {
        this.reportedBy = reportedBy;
    }
}
