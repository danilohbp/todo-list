/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estudo.todo_list.web;

import com.estudo.todo_list.domain.Task;
import com.estudo.todo_list.domain.TaskStatus;
import com.estudo.todo_list.service.TaskService;
import com.estudo.todo_list.web.dto.TaskCreateRequest;
import com.estudo.todo_list.web.dto.TaskResponse;
import com.estudo.todo_list.web.dto.TaskUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author danil
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    
    private final TaskService service;
    
    public TaskController(TaskService service){
        this.service = service;
    }
    
    @GetMapping
    public Page<TaskResponse> list(
        @RequestParam(required = false) String q,
        @RequestParam(required = false) TaskStatus status,
        Pageable pageable
    ){
        return service.list(q, status, pageable).map(this::toResponse);
    }
    
    
    @GetMapping("/{id}")
    public TaskResponse get(@PathVariable Long id) {
        return toResponse(service.get(id));
    }
    
    @PostMapping
    public TaskResponse create(@RequestBody @Valid TaskCreateRequest req) {
        Task task = Task.builder()
                    .title(req.title())
                    .description(req.description())
                    .dueDate(req.dueDate())
                    .build();
        return toResponse(service.create(task));
    }
    
    @PatchMapping("/{id}")
    public TaskResponse update(@PathVariable Long id, @RequestBody @Valid TaskUpdateRequest req) {
        Task updates = Task.builder()
                .title(req.title())
                .description(req.description())
                .dueDate(req.dueDate())
                .status(req.status())
                .build();
        return toResponse(service.update(id, updates));
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
    
    private TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(), 
                task.getTitle(), 
                task.getDescription(), 
                task.getStatus(), 
                task.getDueDate(), 
                task.getCreatedAt(), 
                task.getUpdatedAt()
        );
    }
}
