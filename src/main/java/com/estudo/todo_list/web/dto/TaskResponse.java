
package com.estudo.todo_list.web.dto;

import com.estudo.todo_list.domain.TaskStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import java.time.OffsetDateTime;

/**
 *
 * @author danil
 */
public record TaskResponse(
    Long id,
    String title,
    String description,
    TaskStatus status,
    
    @JsonFormat(pattern = "dd/MM/yyyy")
    LocalDate dueDate,

    @JsonFormat(pattern = "dd/MM/yyyy")
    OffsetDateTime createdAt,

    @JsonFormat(pattern = "dd/MM/yyyy")
    OffsetDateTime updatedAt
) {}