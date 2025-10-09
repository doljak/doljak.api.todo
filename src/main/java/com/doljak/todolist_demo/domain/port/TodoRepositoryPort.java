package com.doljak.todolist_demo.domain.port;


import com.doljak.todolist_demo.application.dto.TodoDTO;
import com.doljak.todolist_demo.model.Todo;

import java.util.List;
import java.util.Optional;

public interface TodoRepositoryPort {
    List<TodoDTO> findAll(Long userId, Boolean done, Boolean includeDeleted);
    Optional<TodoDTO> findById(Long id);
    TodoDTO save(TodoDTO todo);
    void deleteHard(Long id);
    void markDeleted(Long id);
}
