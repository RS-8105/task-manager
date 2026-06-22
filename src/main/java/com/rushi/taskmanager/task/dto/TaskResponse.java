package com.rushi.taskmanager.task.dto;

import com.rushi.taskmanager.task.Priority;
import com.rushi.taskmanager.task.TaskStatus;

import java.time.LocalDate;

public record TaskResponse(Long id,
                                 String title,
                                 String description,
                                 TaskStatus status,
                                 Priority priority,
                                 LocalDate dueDate) {
}
