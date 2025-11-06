package com.example.demo.domain.service;

import com.example.demo.domain.exception.ResourceNotFoundException;
import com.example.demo.domain.model.SampleEntity;
import com.example.demo.domain.repository.SampleRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service Implementation for managing {@link SampleEntity}.
 */
@Slf4j
@Service
@Transactional
public class SampleService {

    private static final String ENTITY_NAME = "sample";
    
    private final SampleRepository sampleRepository;

    public SampleService(SampleRepository sampleRepository) {
        this.sampleRepository = sampleRepository;
    }

    /**
     * Get all the samples.
     *
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<SampleEntity> getAllSamples() {
        log.debug("Request to get all Samples");
        return sampleRepository.findAll();
    }

    /**
     * Get one sample by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<SampleEntity> getSampleById(Long id) {
        log.debug("Request to get Sample : {}", id);
        return sampleRepository.findById(id);
    }

    /**
     * Create a new sample.
     *
     * @param name the name of the sample to create
     * @return the persisted entity
     * @throws DataIntegrityViolationException if the sample with the same name already exists
     */
    public SampleEntity createSample(String name) {
        log.debug("Request to save Sample with name: {}", name);
        try {
            SampleEntity entity = new SampleEntity(name);
            return sampleRepository.save(entity);
        } catch (Exception e) {
            log.error("Error while creating sample: {}", e.getMessage(), e);
            throw new DataIntegrityViolationException("Error while creating sample: " + e.getMessage());
        }
    }

    /**
     * Delete the sample by id.
     *
     * @param id the id of the entity
     * @throws ResourceNotFoundException if the entity does not exist
     */
    public void deleteSample(Long id) {
        log.debug("Request to delete Sample : {}", id);
        if (!sampleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Sample not found with id: " + id);
        }
        sampleRepository.deleteById(id);
    }
}
