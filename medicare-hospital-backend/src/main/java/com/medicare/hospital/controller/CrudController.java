
package com.medicare.hospital.controller;

import jakarta.persistence.Id;
import org.springframework.beans.BeanUtils;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.lang.NonNull;
import java.lang.reflect.Field;
import java.util.List;
import java.util.NoSuchElementException;

public abstract class CrudController<T> {

    protected final JpaRepository<T, Long> repo;

    protected CrudController(JpaRepository<T, Long> repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<T> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public T one(@PathVariable @NonNull Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Record not found: " + id));
    }

    @PostMapping
    public ResponseEntity<T> create(@NonNull @RequestBody T item) {
        T saved = repo.save(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public T update(@PathVariable @NonNull Long id, @NonNull @RequestBody T item) {

        T existing = repo.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Record not found: " + id));

        String idField = findIdField(existing.getClass());

        BeanUtils.copyProperties(item, existing, idField);

        return repo.save(existing);
    }

    private String findIdField(Class<?> type) {

        Class<?> current = type;

        while (current != null && current != Object.class) {

            for (Field field : current.getDeclaredFields()) {
                if (field.isAnnotationPresent(Id.class)) {
                    return field.getName();
                }
            }

            current = current.getSuperclass();
        }

        throw new IllegalStateException("No @Id field found in " + type.getName());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NonNull Long id) {

        if (!repo.existsById(id)) {
            throw new NoSuchElementException("Record not found: " + id);
        }

        repo.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
