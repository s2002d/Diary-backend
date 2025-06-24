package com.example.demo.controller;

import com.example.demo.dto.CreateTaskRequest;
import com.example.demo.service.TaskService;
import com.example.demo.model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/task")

public class TaskController {

    private final TaskService taskService;

    private TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks(){
        return taskService.getAllTasks();
    }

    @PostMapping
    public Task createTask(@RequestBody CreateTaskRequest request){
        return taskService.createTask(request.getTitle(), request.getStartTime());
    }

    @PutMapping("/{id}/complete")
    public Task completeTask(@PathVariable Long id){
        return taskService.completeTask(id);
    }

//    @PutMapping("/{id}/start")
//    public Object startTask(@PathVariable Long id){
//        return taskService.startTask(id);
//    }
}
