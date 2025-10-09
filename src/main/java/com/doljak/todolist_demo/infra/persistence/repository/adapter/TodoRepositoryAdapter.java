package com.doljak.todolist_demo.infra.persistence.repository.adapter;

import com.doljak.todolist.model.Todo;
import com.doljak.todolist.model.TodoDates;
import com.doljak.todolist_demo.domain.port.TodoRepositoryPort;
import com.doljak.todolist_demo.infra.persistence.entity.TodoEntity;
import com.doljak.todolist_demo.infra.persistence.repository.TodoJpaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class TodoRepositoryAdapter implements TodoRepositoryPort {

    private final TodoJpaRepository jpa;

    public TodoRepositoryAdapter(TodoJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<List<Todo>> findAll(Long userId, Boolean done, Boolean includeDeleted) {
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
        var list = entities.stream().map(this::toDomain).toList();
        return new ResponseEntity<>(list, null, 200);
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

    private Todo toDomain(TodoEntity e) {
        Todo todo = new Todo();
        todo.setId(e.getId());
        todo.setCompromisse(e.getCompromisse());
        todo.setDescription(e.getDescription());
        todo.setDone(Boolean.TRUE.equals(e.getDone()));
        todo.setDeletedFlag(Boolean.TRUE.equals(e.getDeletedFlag()));
        todo.setUserId(e.getUserId());

        TodoDates dates= new TodoDates();
        dates.setCreatedAt(e.getCreatedAt());
        dates.setUpdatedAt(e.getUpdatedAt());
        dates.setFinishedAt(e.getFinishedAt());
        todo.setDates(dates);

        return todo;
    }

    private TodoEntity toEntity(Todo todo) {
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
