package com.example.demo.application.mapper;

import com.example.demo.application.dto.SampleDto;
import com.example.demo.domain.model.SampleEntity;
import org.springframework.stereotype.Component;

@Component
public class SampleMapper {
    
    public SampleDto toDto(SampleEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return new SampleDto(
            entity.getId(),
            entity.getName(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
    
    public SampleEntity toEntity(SampleDto dto) {
        if (dto == null) {
            return null;
        }
        
        SampleEntity entity = new SampleEntity(dto.getName());
        entity.setId(dto.getId());
        // Note: createdAt and updatedAt are managed by the entity itself
        return entity;
    }
}
