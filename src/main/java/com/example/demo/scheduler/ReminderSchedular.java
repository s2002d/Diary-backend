package com.example.demo.scheduler;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import com.example.demo.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component

public class ReminderSchedular {

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private TaskRepository taskRepository;

    // Run every minute
    @Scheduled(fixedRate = 60_000)
    public void checkUnstartedTasks() {
        List<Task> overdueTasks = taskRepository.findByStartedFalseAndEstimatedStartTimeBefore(LocalDateTime.now());

        overdueTasks.forEach(task -> {
            System.out.println("REMINDER: You missed the estimated start time for task: " + task.getTitle());
            // TODO: Send browser push/email notification here
        });
    }
}
