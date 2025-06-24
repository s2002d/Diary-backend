package com.example.demo.dto;

import lombok.Setter;

import java.time.LocalDateTime;

public class CreateTaskRequest {

    @Setter
    private String title;
    private LocalDateTime startTime;

    public String getTitle() {
        return title;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime StartTime) {
        this.startTime = startTime;
    }
}
