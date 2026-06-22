package com.rushi.taskmanager.task.dto;

import com.rushi.taskmanager.task.Priority;
import com.rushi.taskmanager.task.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TaskCreateRequest(@NotBlank String title,
                      @NotBlank @Size(max = 500) String description,
                      @NotNull TaskStatus status,
                      @NotNull Priority priority,
                      LocalDate dueDate) {
}
