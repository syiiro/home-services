package com.family.homeservice.chore;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "chores")
public class Chore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(nullable = false, length = 80)
    private String assigneeLabel;

    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private ChoreStatus status = ChoreStatus.TODO;

    @Column(nullable = false, length = 50)
    private String createdByUsername;

    @Column(nullable = false)
    private Instant updatedAt = Instant.now();

    protected Chore() {}

    public Chore(String title, String assigneeLabel, LocalDate dueDate, String createdByUsername) {
        this.title = title.trim();
        this.assigneeLabel = assigneeLabel.trim();
        this.dueDate = dueDate;
        this.status = ChoreStatus.TODO;
        this.createdByUsername = createdByUsername;
        this.updatedAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAssigneeLabel() { return assigneeLabel; }
    public LocalDate getDueDate() { return dueDate; }
    public ChoreStatus getStatus() { return status; }
    public String getCreatedByUsername() { return createdByUsername; }
    public Instant getUpdatedAt() { return updatedAt; }

    public void setTitle(String title) {
        this.title = title.trim();
        this.updatedAt = Instant.now();
    }

    public void setAssigneeLabel(String assigneeLabel) {
        this.assigneeLabel = assigneeLabel.trim();
        this.updatedAt = Instant.now();
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
        this.updatedAt = Instant.now();
    }

    public void toggleStatus() {
        this.status = (this.status == ChoreStatus.TODO) ? ChoreStatus.DONE : ChoreStatus.TODO;
        this.updatedAt = Instant.now();
    }
}