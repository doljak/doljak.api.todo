package com.doljak.todolist_demo.application.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.OffsetDateTime;

@Data
public class TodoDatesDTO {
    private OffsetDateTime createdAt;

    private OffsetDateTime updatedAt;

    private OffsetDateTime finishedAt;
}
