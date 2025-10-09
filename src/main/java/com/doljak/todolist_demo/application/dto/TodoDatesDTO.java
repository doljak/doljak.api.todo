package com.doljak.todolist_demo.application.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.OffsetDateTime;

public class TodoDatesDTO {
    private OffsetDateTime createdAt;

    private OffsetDateTime updatedAt;

    private OffsetDateTime finishedAt;
}
