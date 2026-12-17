package com.family.homeservice.maintenance;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class MaintenanceCreateRequest {

    @NotBlank(message = "Item or area name is required.")
    @Size(max = 120, message = "Must be 120 characters or fewer.")
    private String areaOrItem;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate lastServicedDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate nextDueDate;

    @Size(max = 500, message = "Notes must be 500 characters or fewer.")
    private String notes;

    public String getAreaOrItem() { return areaOrItem; }
    public void setAreaOrItem(String areaOrItem) { this.areaOrItem = areaOrItem; }

    public LocalDate getLastServicedDate() { return lastServicedDate; }
    public void setLastServicedDate(LocalDate lastServicedDate) { this.lastServicedDate = lastServicedDate; }

    public LocalDate getNextDueDate() { return nextDueDate; }
    public void setNextDueDate(LocalDate nextDueDate) { this.nextDueDate = nextDueDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}