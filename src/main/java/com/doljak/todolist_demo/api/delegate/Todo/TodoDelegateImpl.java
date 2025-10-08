package com.doljak.todolist_demo.api.delegate.Todo;

import com.doljak.todolist.api.TodosApi;
import com.doljak.todolist.model.Todo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TodoDelegateImpl implements TodosApi {

    @Override
    public ResponseEntity<List<Todo>> todosGet(Long userId, Boolean done, Boolean includeDeleted) {
        return null;
    }

    @Override
    public ResponseEntity<Todo> todosIdGet(Long id) {
        return null;
    }

    @Override
    public ResponseEntity<Void> todosIdDelete(Long id, Boolean hard) {
        return null;
    }

    @Override
    public ResponseEntity<Todo> todosPost(com.doljak.todolist.model.CreateTodoRequest req) {
        return null;
    }

    @Override
    public ResponseEntity<Todo> todosIdPatch(Long id, com.doljak.todolist.model.PatchTodoRequest body) {
        return null;
    }

}
