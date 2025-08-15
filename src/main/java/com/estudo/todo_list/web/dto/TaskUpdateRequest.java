/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estudo.todo_list.web.dto;

import com.estudo.todo_list.domain.TaskStatus;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/**
 *
 * @author danil
 */
public record TaskUpdateRequest (
    @Size(max = 120) String title,
    @Size(max = 4000) String description,
    LocalDate dueDate,
    TaskStatus status
) {}
