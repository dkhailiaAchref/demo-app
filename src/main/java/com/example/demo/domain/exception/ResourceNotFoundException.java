package com.example.demo.domain.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * Exception thrown when a requested resource is not found.
 */
public class ResourceNotFoundException extends ResponseStatusException {

    /**
     * Constructs a new ResourceNotFoundException with the specified detail message.
     *
     * @param message the detail message
     */
    public ResourceNotFoundException(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }

    /**
     * Constructs a new ResourceNotFoundException with the specified resource name and ID.
     *
     * @param resourceName the name of the resource that was not found
     * @param id the ID of the resource that was not found
     */
    public ResourceNotFoundException(String resourceName, Object id) {
        super(HttpStatus.NOT_FOUND, String.format("%s not found with id: %s", resourceName, id));
    }
}
