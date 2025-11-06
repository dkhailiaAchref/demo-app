package com.example.demo.domain.repository;

import com.example.demo.domain.model.SampleEntity;
import java.util.List;
import java.util.Optional;

/**
 * Repository for managing SampleEntity persistence operations.
 */
public interface SampleRepository {
    List<SampleEntity> findAll();
    Optional<SampleEntity> findById(Long id);
    boolean existsById(Long id);
    SampleEntity save(SampleEntity entity);
    void deleteById(Long id);
}
