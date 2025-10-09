package com.doljak.todolist_demo.application.dto;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class TodoDTO {
    private Long id;
    private String compromisse;
    private String description;
    private boolean done;
    private boolean deletedFlag;
    private Long userId;
    private TodoDatesDTO dates;
}