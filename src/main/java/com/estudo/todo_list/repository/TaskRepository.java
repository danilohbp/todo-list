package com.estudo.todo_list.repository;

import com.estudo.todo_list.domain.Task;
import com.estudo.todo_list.domain.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author danil
 */
public interface TaskRepository extends JpaRepository<Task, Long> {
    Page<Task> findByStatus(TaskStatus status, Pageable pageable);
    Page<Task> findByTitleContainingIgnoreCase(String q, Pageable pageable);
}