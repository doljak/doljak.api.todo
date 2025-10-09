package com.doljak.todolist_demo.infra.persistence.repository.adapter;

import com.doljak.todolist_demo.application.dto.TodoDTO;
import com.doljak.todolist_demo.application.mapper.TodoMapper;
import com.doljak.todolist_demo.domain.port.TodoRepositoryPort;
import com.doljak.todolist_demo.infra.persistence.entity.TodoEntity;
import com.doljak.todolist_demo.infra.persistence.repository.TodoJpaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class TodoRepositoryAdapter implements TodoRepositoryPort {

    private final TodoJpaRepository jpa;
    private final TodoMapper todoMapper;

    public TodoRepositoryAdapter(TodoJpaRepository jpa, TodoMapper todoMapper) {
        this.jpa = jpa;
        this.todoMapper = todoMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TodoDTO> findAll(Long userId, Boolean done, Boolean includeDeleted) {
        Specification<TodoEntity> spec = Specification.where(null);

        if (userId != null) {
            spec = spec.and((root, q, cb) -> cb.equal(root.get("userId"), userId));
        }
        if (done != null) {
            spec = spec.and((root, q, cb) -> cb.equal(root.get("done"), done));
        }
        if (!Boolean.TRUE.equals(includeDeleted)) {
            spec = spec.and((root, q, cb) -> cb.isFalse(root.get("deletedFlag")));
        }

        var entities = jpa.findAll(spec, Sort.by("id"));
        List<TodoDTO> list = entities.stream().map(todoMapper::toDomain).toList();
        return list;
    }

//    @Override
//    @Transactional(readOnly = true)
//    public Optional<Todo> findById(Long id) {
//        return jpa.findById(id).map(this::toDomain);
//    }
//
//    @Override
//    public Todo save(Todo todo) {
//        TodoEntity entity = toEntity(todo);
//        TodoEntity saved = jpa.save(entity);
//        return toDomain(saved);
//    }
//
//    @Override
//    public void deleteHard(Long id) {
//        jpa.deleteById(id);
//    }
//
//    @Override
//    public void markDeleted(Long id) {
//        TodoEntity e = jpa.findById(id).orElseThrow(() -> new EntityNotFoundException("Todo not found"));
//        e.setDeletedFlag(Boolean.TRUE);
//        if (Boolean.TRUE.equals(e.getDone()) && e.getFinishedAt() == null) {
//            e.setFinishedAt(OffsetDateTime.now());
//        }
//        // flush automático ao final da transação
//    }

}
