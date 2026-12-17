package com.family.homeservice.chore;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class ChoreCreateRequest {

    @NotBlank(message = "Chore title is required.")
    @Size(max = 120, message = "Chore title must be 120 characters or fewer.")
    private String title;

    @NotBlank(message = "Please specify who this chore is for.")
    @Size(max = 80, message = "Assignee must be 80 characters or fewer.")
    private String assigneeLabel;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dueDate;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAssigneeLabel() { return assigneeLabel; }
    public void setAssigneeLabel(String assigneeLabel) { this.assigneeLabel = assigneeLabel; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}