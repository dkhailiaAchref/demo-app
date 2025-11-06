package com.example.demo.infrastructure.persistence.repository;

import com.example.demo.domain.model.SampleEntity;
import com.example.demo.domain.repository.SampleRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaSampleRepository extends JpaRepository<SampleEntity, Long>, SampleRepository {
    
    // Custom query methods can be added here
    // The implementation will be provided by Spring Data JPA
}
