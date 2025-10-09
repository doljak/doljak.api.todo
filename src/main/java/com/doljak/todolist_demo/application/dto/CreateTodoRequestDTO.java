package com.doljak.todolist_demo.application.dto;

import lombok.Data;

@Data
public class CreateTodoRequestDTO {
    private String compromisse;

    private String description;

    private Long userId;

    private Boolean done = false;
}
