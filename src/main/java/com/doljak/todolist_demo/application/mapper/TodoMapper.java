package com.doljak.todolist_demo.application.mapper;

import com.doljak.todolist_demo.application.dto.CreateTodoRequestDTO;
import com.doljak.todolist_demo.application.dto.PatchTodoRequestDTO;
import com.doljak.todolist_demo.model.CreateTodoRequest;
import com.doljak.todolist_demo.model.PatchTodoRequest;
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

    public Todo toApi(TodoDTO todoDTO) {
        Todo todo = new Todo();
        todo.setId(todoDTO.getId());
        todo.setCompromisse(todoDTO.getCompromisse());
        todo.setDescription(todoDTO.getDescription());
        todo.setDone(Boolean.TRUE.equals(todoDTO.isDone()));
        todo.setDeletedFlag(Boolean.TRUE.equals(todoDTO.isDeletedFlag()));
        todo.setUserId(todoDTO.getUserId());

        TodoDates dates= new TodoDates();
        dates.setCreatedAt(todoDTO.getDates().getCreatedAt());
        dates.setUpdatedAt(todoDTO.getDates().getUpdatedAt());
        dates.setFinishedAt(todoDTO.getDates().getFinishedAt());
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

    public TodoEntity toCompleteEntity(CreateTodoRequestDTO createTodoRequestDTO) {
        TodoEntity todoEntity = new TodoEntity();
        todoEntity.setCompromisse(createTodoRequestDTO.getCompromisse());
        todoEntity.setDescription(createTodoRequestDTO.getDescription());
        todoEntity.setUserId(createTodoRequestDTO.getUserId());
        todoEntity.setDone(createTodoRequestDTO.getDone() != null ? createTodoRequestDTO.getDone() : Boolean.FALSE);
        todoEntity.setDeletedFlag(Boolean.FALSE);
        return todoEntity;
    }

    public CreateTodoRequestDTO toCreateDto(CreateTodoRequest createTodoRequest) {
        CreateTodoRequestDTO dto = new CreateTodoRequestDTO();
        dto.setCompromisse(createTodoRequest.getCompromisse());
        dto.setDescription(createTodoRequest.getDescription());
        dto.setUserId(createTodoRequest.getUserId());
        dto.setDone(createTodoRequest.getDone());
        return dto;
    }

    public PatchTodoRequestDTO toPatchDto(PatchTodoRequest patchTodoRequest) {
        PatchTodoRequestDTO patchTodoRequestDTO = new PatchTodoRequestDTO();
        patchTodoRequestDTO.setCompromisse(patchTodoRequest.getCompromisse());
        patchTodoRequestDTO.setDescription(patchTodoRequest.getDescription());
        patchTodoRequestDTO.setDone(patchTodoRequest.getDone());
        return patchTodoRequestDTO;
    }
}
