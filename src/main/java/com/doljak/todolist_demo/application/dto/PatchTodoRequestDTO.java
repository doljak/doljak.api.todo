package com.doljak.todolist_demo.application.dto;

import lombok.Data;

@Data
public class PatchTodoRequestDTO {
    private String compromisse;

    private String description;

    private Boolean done;
}
