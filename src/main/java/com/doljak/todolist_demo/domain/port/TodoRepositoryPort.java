package com.doljak.todolist_demo.domain.port;


import com.doljak.todolist_demo.application.dto.TodoDTO;

import java.util.List;

public interface TodoRepositoryPort {
    List<TodoDTO> findAll(Long userId, Boolean done, Boolean includeDeleted);
//    Optional<Todo> findById(Long id);
//    Todo save(Todo todo);
//    void deleteHard(Long id);
//    void markDeleted(Long id);
}
