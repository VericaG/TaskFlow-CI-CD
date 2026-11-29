package com.example.taskflow.dto;

import com.example.taskflow.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(

        @NotBlank(message = "Task title is required")
        @Size(max = 150, message = "Title must not exceed 150 characters")
        String title,

        String description,

        TaskStatus status

) {
}
