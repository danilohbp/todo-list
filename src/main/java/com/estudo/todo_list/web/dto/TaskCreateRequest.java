/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estudo.todo_list.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/**
 *
 * @author danil
 */
public record TaskCreateRequest(
    @NotBlank @Size(max = 120) String title,
    @Size(max = 4000) String description,
    LocalDate dueDate
) {}