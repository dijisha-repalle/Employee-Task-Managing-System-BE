package com.example.SpringDemoMavenApplication.Model;

import lombok.Data;

import java.time.LocalDate;
@Data
public class CreateTaskRequestDTO {

    private String title;
    private String description;
    private LocalDate dueDate;

    // Optional: assign at creation time
    private Long assignedToId;
    private Long assignedById;

    private TaskPriority priority;
    private String comment;
}
