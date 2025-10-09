package com.doljak.todolist_demo.api;

import com.doljak.todolist.api.TodosApi;
import com.doljak.todolist.model.Todo;
import com.doljak.todolist_demo.infra.persistence.repository.adapter.TodoRepositoryAdapter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TodoApiDelegateImpl implements TodosApi {

    private final TodoRepositoryAdapter todoRepositoryAdapter;

    public TodoApiDelegateImpl(TodoRepositoryAdapter todoRepositoryAdapter) {
        this.todoRepositoryAdapter = todoRepositoryAdapter;
    }

    @Override
    public ResponseEntity<List<Todo>> todosGet(Long userId, Boolean done, Boolean includeDeleted) {
        var list = todoRepositoryAdapter.findAll(userId, done, includeDeleted == null ? false : includeDeleted);
        return list;

    }
}
