package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
public class TasksController {
    private final TaskService tasks;

    public TasksController(TaskService tasks) {
        this.tasks = tasks;
    }

    @PostMapping(
            value = "/tasks",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public TasksResponse create(@Valid @RequestBody TasksRequest req) {
        return tasks.createTasks(req);
    }
    @GetMapping(value = "/tasks/status/{task_id}")
    public TaskStatusResponse status(@PathVariable("task_id") String id) {
        return tasks.getStatus(id);

    }


}
