/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estudo.todo_list.web;

import com.estudo.todo_list.domain.Task;
import com.estudo.todo_list.domain.TaskStatus;
import com.estudo.todo_list.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author danil
 */

@Controller
@RequestMapping("/tasks")
public class TaskPageControlller {
    
    private final TaskService service;
    
    public TaskPageControlller(TaskService service) {
        this.service = service;
    }
    
    @GetMapping
    public String listing(
        @RequestParam(required = false) String q,
        @RequestParam(required = false) TaskStatus status,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        Model model
    ) {
        var pageResult = service.list(q, status, PageRequest.of(page, size));
        model.addAttribute("page", pageResult);
        model.addAttribute("tasks", pageResult.getContent());
        model.addAttribute("q", q);
        model.addAttribute("status", status);
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("taskForm", new Task());
        return "tasks/list";
    }
    
    @PostMapping
    public String create(@ModelAttribute("taskform") @Valid Task form, BindingResult br, Model model) {
        if (br.hasErrors()) {
            return "redirect:/tasks";
        }
        
        service.create(form);
        return "redirect:/tasks";
    }
    
    @PostMapping("/{id}/toggle")
    public String toggle(@PathVariable Long id) {
        var t = service.get(id);
        t.setStatus(t.getStatus() == TaskStatus.DONE ? TaskStatus.PENDING : TaskStatus.DONE);
        service.update(id, t);
        return "redirect:/tasks";
    }
    
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/tasks";
    }
}
