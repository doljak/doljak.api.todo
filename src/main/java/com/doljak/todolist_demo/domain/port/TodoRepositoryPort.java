package com.doljak.todolist_demo.domain.port;


import com.doljak.todolist.model.Todo;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface TodoRepositoryPort {
    ResponseEntity<List<Todo>> findAll(Long userId, Boolean done, Boolean includeDeleted);
//    Optional<Todo> findById(Long id);
//    Todo save(Todo todo);
//    void deleteHard(Long id);
//    void markDeleted(Long id);
}
