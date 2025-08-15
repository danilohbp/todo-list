package com.estudo.todo_list.service;

import com.estudo.todo_list.domain.Task;
import com.estudo.todo_list.domain.TaskStatus;
import com.estudo.todo_list.repository.TaskRepository;
import java.util.NoSuchElementException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 *
 * @author danil
 */

@Service
public class TaskService {
    
    private final TaskRepository repo;
    
    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }
    
    public Page<Task> list(String q, TaskStatus status, Pageable pageable) {
        if (q != null && !q.isBlank()) return repo.findByTitleContainingIgnoreCase(q, pageable);
        if (status != null) return repo.findByStatus(status, pageable);
        return repo.findAll(pageable);
    }
    
    public Task get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Task not found: " + id));
    }
    
    public Task create(Task task) {
        task.setId(null);
        return repo.save(task);
    }
    
    public Task update(Long id, Task updates) {
        Task current = get(id);
        if (updates.getTitle() != null) current.setTitle(updates.getTitle());
        if (updates.getDescription() != null) current.setDescription(updates.getDescription());
        if (updates.getDueDate() != null) current.setDueDate(updates.getDueDate());
        if (updates.getStatus() != null) current.setStatus(updates.getStatus());
        return repo.save(current);
    }
    
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NoSuchElementException("Task not found: " +  id);
        repo.deleteById(id);
    }
}
