package com.rushi.taskmanager.GlobalExceptionHandling;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(String message) {
        super(message);
    }

}
