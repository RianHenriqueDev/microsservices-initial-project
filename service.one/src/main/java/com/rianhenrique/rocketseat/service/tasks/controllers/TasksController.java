package com.rianhenrique.rocketseat.service.tasks.controllers;

import com.rianhenrique.rocketseat.service.tasks.dto.TaskRequest;
import com.rianhenrique.rocketseat.service.tasks.entities.TasksEntity;
import com.rianhenrique.rocketseat.service.tasks.repositories.TasksRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    private TasksRepository tasksRepository;

    public TasksController(TasksRepository tasksRepository) {
        this.tasksRepository = tasksRepository;
    }

    @PostMapping("")
    public ResponseEntity<TasksEntity> save(@RequestBody TaskRequest taskRequest) {
        TasksEntity tasksEntity = new TasksEntity();
        BeanUtils.copyProperties(taskRequest, tasksEntity);
        return ResponseEntity.ok(tasksRepository.save(tasksEntity));
    }
}
