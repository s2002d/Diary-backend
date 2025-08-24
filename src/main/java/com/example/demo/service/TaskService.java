package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service

public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task>getAllTasks(){
        return taskRepository.findAll();
    }

    public Task createTask(String title, LocalDateTime startTime){
        Task task = new Task();
        task.setTitle(title);
        task.setEstimatedStartTime(startTime);
        task.setCompleted(false);
        task.setStarted(false);

        task.setCreatedAt(LocalDateTime.now());
        Task saved = taskRepository.save(task);
        return saved;
    }

    public Task startTask(Long id){
        return taskRepository.findById(id).map(t-> {
            t.setStarted(true);
            return taskRepository.save(t);
        }).orElseThrow(()->new RuntimeException("Task not found"));

    }

    public Task completeTask(Long id){
        return taskRepository.findById(id).map(t-> {
            t.setCompleted(true);
            return taskRepository.save(t);
        }).orElseThrow(()->new RuntimeException("Task not found"));
    }
}
