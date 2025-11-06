package com.example.demo.infrastructure.api.controller;

import com.example.demo.application.dto.SampleDto;
import com.example.demo.application.mapper.SampleMapper;
import com.example.demo.domain.model.SampleEntity;
import com.example.demo.domain.service.SampleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * REST controller for managing Sample entities.
 */
@Slf4j
@RestController
@Tag(name = "Samples", description = "APIs for managing sample resources")
@RequestMapping(value = "/api/samples", produces = MediaType.APPLICATION_JSON_VALUE)
public class SampleController {

    private static final String ENTITY_NAME = "sample";
    
    private final SampleService sampleService;
    private final SampleMapper sampleMapper;

    public SampleController(SampleService sampleService, SampleMapper sampleMapper) {
        this.sampleService = sampleService;
        this.sampleMapper = sampleMapper;
    }

    /**
     * GET /api/samples : Get all samples.
     *
     * @return the ResponseEntity with status 200 (OK) and the list of samples
     */
    @GetMapping
    @Operation(summary = "Get all samples", description = "Retrieves a list of all sample resources")
    @ApiResponse(
        responseCode = "200",
        description = "Successfully retrieved list of samples",
        content = @Content(
            mediaType = MediaType.APPLICATION_JSON_VALUE,
            array = @ArraySchema(schema = @Schema(implementation = SampleDto.class))
        )
    )
    public ResponseEntity<List<SampleDto>> getAllSamples() {
        log.debug("REST request to get all Samples");
        try {
            List<SampleEntity> samples = sampleService.getAllSamples();
            return ResponseEntity.ok().body(samples.stream()
                .map(sampleMapper::toDto)
                .toList());
        } catch (Exception e) {
            log.error("Error retrieving samples: {}", e.getMessage(), e);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error retrieving samples");
        }
    }

    /**
     * GET /api/samples/:id : Get a sample by ID.
     *
     * @param id the ID of the sample to retrieve
     * @return the ResponseEntity with status 200 (OK) and the sample, or status 404 (Not Found)
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get sample by ID", description = "Retrieves a specific sample by its ID")
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved sample",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = SampleDto.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Sample not found",
            content = @Content(schema = @Schema(hidden = true))
        )
    })
    public ResponseEntity<SampleDto> getSampleById(
            @Parameter(description = "ID of the sample to be retrieved", required = true, example = "1")
            @PathVariable Long id) {
        log.debug("REST request to get Sample : {}", id);
        return sampleService.getSampleById(id)
                .map(sampleMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sample not found with id: " + id));
    }

    /**
     * POST /api/samples : Create a new sample.
     *
     * @param sampleDto the sample to create
     * @return the ResponseEntity with status 201 (Created) and the created sample in body,
     *         or with status 400 (Bad Request) if the sample has an invalid ID
     */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Create a new sample", description = "Creates a new sample resource")
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Successfully created sample",
            content = @Content(
                mediaType = MediaType.APPLICATION_JSON_VALUE,
                schema = @Schema(implementation = SampleDto.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid input",
            content = @Content(schema = @Schema(hidden = true))
        )
    })
    public ResponseEntity<SampleDto> createSample(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Sample object that needs to be created",
                required = true,
                content = @Content(
                    schema = @Schema(implementation = SampleDto.class),
                    examples = @ExampleObject(
                        name = "sampleRequest",
                        value = "{\"name\": \"Sample Name\", \"description\": \"Sample Description\"}"
                    )
                )
            )
            @Valid @RequestBody SampleDto sampleDto) {
        log.debug("REST request to save Sample : {}", sampleDto);
        if (sampleDto.getId() != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A new sample cannot already have an ID");
        }
        
        try {
            SampleEntity entity = sampleMapper.toEntity(sampleDto);
            SampleEntity created = sampleService.createSample(entity.getName());
            return new ResponseEntity<>(sampleMapper.toDto(created), HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Error creating sample: {}", e.getMessage(), e);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error creating sample");
        }
    }

    /**
     * DELETE /api/samples/:id : Delete a sample by ID.
     *
     * @param id the ID of the sample to delete
     * @return the ResponseEntity with status 204 (NO_CONTENT)
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a sample", description = "Deletes a specific sample by its ID")
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Successfully deleted sample",
            content = @Content(schema = @Schema(hidden = true))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Sample not found",
            content = @Content(schema = @Schema(hidden = true))
        )
    })
    public ResponseEntity<Void> deleteSample(
            @Parameter(description = "ID of the sample to be deleted", required = true, example = "1")
            @PathVariable Long id) {
        log.debug("REST request to delete Sample : {}", id);
        try {
            sampleService.deleteSample(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Error deleting sample with id {}: {}", id, e.getMessage(), e);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error deleting sample with id: " + id);
        }
    }
}
