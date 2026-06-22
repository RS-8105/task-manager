package com.rushi.taskmanager.task.controller;

import com.rushi.taskmanager.task.TaskStatus;
import com.rushi.taskmanager.task.dto.TaskCreateRequest;
import com.rushi.taskmanager.task.dto.TaskResponse;
import com.rushi.taskmanager.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/create")
    public TaskResponse createTask(@Valid @RequestBody TaskCreateRequest request){
        return taskService.createTask(request);
    }

    @GetMapping("/tasks")
    public List<TaskResponse> fetchTask(@RequestParam int page,
                                        @RequestParam int size,
                                        @RequestParam String sortBy,
                                        @RequestParam String direction,
                                        @RequestParam(required = false)TaskStatus status){
        return taskService.fetchTasks(page,
                size,
                sortBy,
                direction,
                status);
    }

    @GetMapping("/{id}")
    public TaskResponse fetchTaskById(@PathVariable Long id){
        return taskService.fetchTaskById(id);
    }

    @PutMapping("/update/{id}")
    public TaskResponse updateTaskById(@PathVariable Long id, @RequestBody TaskCreateRequest request){
        return taskService.updateTask(id, request);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id){
        return taskService.deleteTask(id);
    }

    @PatchMapping("/restore/{id}")
    public TaskResponse undoDelete(@PathVariable Long id){
        return taskService.undoDelete(id);
    }
}
