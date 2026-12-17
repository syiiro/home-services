package com.family.homeservice.maintenance;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "maintenance_tasks")
public class MaintenanceTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String areaOrItem;

    private LocalDate lastServicedDate;

    private LocalDate nextDueDate;

    @Column(length = 500)
    private String notes;

    @Column(nullable = false, length = 50)
    private String updatedByUsername;

    @Column(nullable = false)
    private Instant updatedAt = Instant.now();

    protected MaintenanceTask() {}

    public MaintenanceTask(String areaOrItem, LocalDate lastServicedDate,
                           LocalDate nextDueDate, String notes, String updatedByUsername) {
        this.areaOrItem = areaOrItem.trim();
        this.lastServicedDate = lastServicedDate;
        this.nextDueDate = nextDueDate;
        this.notes = (notes == null) ? "" : notes.trim();
        this.updatedByUsername = updatedByUsername;
        this.updatedAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getAreaOrItem() { return areaOrItem; }
    public LocalDate getLastServicedDate() { return lastServicedDate; }
    public LocalDate getNextDueDate() { return nextDueDate; }
    public String getNotes() { return notes; }
    public String getUpdatedByUsername() { return updatedByUsername; }
    public Instant getUpdatedAt() { return updatedAt; }

    public void markServicedToday(String actorUsername) {
        this.lastServicedDate = LocalDate.now();
        this.updatedByUsername = actorUsername;
        this.updatedAt = Instant.now();
    }

    public boolean isOverdue() {
        return nextDueDate != null && nextDueDate.isBefore(LocalDate.now());
    }
}