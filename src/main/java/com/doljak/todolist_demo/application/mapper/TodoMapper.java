package com.doljak.todolist_demo.application.mapper;

import com.doljak.todolist_demo.model.Todo;
import com.doljak.todolist_demo.model.TodoDates;
import com.doljak.todolist_demo.application.dto.TodoDTO;
import com.doljak.todolist_demo.application.dto.TodoDatesDTO;
import com.doljak.todolist_demo.infra.persistence.entity.TodoEntity;
import org.springframework.stereotype.Component;

@Component
public class TodoMapper {

    public TodoDTO toDomain(TodoEntity e) {
        TodoDTO todoDTO = new TodoDTO();
        todoDTO.setId(e.getId());
        todoDTO.setCompromisse(e.getCompromisse());
        todoDTO.setDescription(e.getDescription());
        todoDTO.setDone(Boolean.TRUE.equals(e.getDone()));
        todoDTO.setDeletedFlag(Boolean.TRUE.equals(e.getDeletedFlag()));
        todoDTO.setUserId(e.getUserId());

        TodoDatesDTO dates= new TodoDatesDTO();
        dates.setCreatedAt(e.getCreatedAt());
        dates.setUpdatedAt(e.getUpdatedAt());
        dates.setFinishedAt(e.getFinishedAt());
        todoDTO.setDates(dates);

        return todoDTO;
    }

    public Todo toApi(TodoDTO e) {
        Todo todo = new Todo();
        todo.setId(e.getId());
        todo.setCompromisse(e.getCompromisse());
        todo.setDescription(e.getDescription());
        todo.setDone(Boolean.TRUE.equals(e.isDone()));
        todo.setDeletedFlag(Boolean.TRUE.equals(e.isDeletedFlag()));
        todo.setUserId(e.getUserId());

        TodoDates dates= new TodoDates();
        dates.setCreatedAt(e.getDates().getCreatedAt());
        dates.setUpdatedAt(e.getDates().getUpdatedAt());
        dates.setFinishedAt(e.getDates().getFinishedAt());
        todo.setDates(dates);

        return todo;
    }

    public TodoEntity toEntity(Todo todo) {
        TodoEntity todoEntity = new TodoEntity();
        // se update preservar id
        try {
            var idField = TodoEntity.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(todoEntity, todo.getId());
        } catch (Exception ignored) {}
        todoEntity.setCompromisse(todo.getCompromisse());
        todoEntity.setDescription(todo.getDescription());
        todoEntity.setDone(todo.getDone());
        todoEntity.setDeletedFlag(todo.getDeletedFlag());
        todoEntity.setUserId(todo.getUserId());
        todoEntity.setFinishedAt(todo.getDates().getFinishedAt());
        return todoEntity;
    }
}
