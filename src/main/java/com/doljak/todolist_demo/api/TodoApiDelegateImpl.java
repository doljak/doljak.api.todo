package com.doljak.todolist_demo.api;

import com.doljak.todolist_demo.api.TodosApi;
import com.doljak.todolist_demo.model.Todo;
import com.doljak.todolist_demo.application.dto.TodoDTO;
import com.doljak.todolist_demo.application.mapper.TodoMapper;
import com.doljak.todolist_demo.infra.persistence.repository.adapter.TodoRepositoryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TodoApiDelegateImpl implements TodosApi {

    private final TodoRepositoryAdapter todoRepositoryAdapter;
    private final TodoMapper todoMapper;

    public TodoApiDelegateImpl(TodoRepositoryAdapter todoRepositoryAdapter, TodoMapper todoMapper) {
        this.todoRepositoryAdapter = todoRepositoryAdapter;
        this.todoMapper = todoMapper;
    }

    @Override
    public ResponseEntity<List<Todo>> todosGet(Long userId, Boolean done, Boolean includeDeleted) {
        List<TodoDTO> list = todoRepositoryAdapter.findAll(userId, done, includeDeleted == null ? false : includeDeleted);
        List<Todo> response = list.stream()
                .map(todoMapper::toApi)
                .toList();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<Todo> todosIdGet(Long id) {
        return todoRepositoryAdapter.findById(id)
                .map(todoMapper::toApi)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
