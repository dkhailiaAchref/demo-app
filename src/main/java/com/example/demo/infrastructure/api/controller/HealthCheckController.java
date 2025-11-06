package com.example.demo.infrastructure.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestController
@Tag(name = "Health Check", description = "Health check endpoints")
public class HealthCheckController {

    @GetMapping(value = "/health", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Check application health",
            description = "Returns the current health status of the application",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Application is healthy",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = Map.class),
                                    examples = @ExampleObject(
                                            name = "healthResponse",
                                            value = "{\n  \"status\": \"UP\",\n  \"service\": \"Demo Application\",\n  \"timestamp\": 1636123456789\n}"
                                    )
                            )
                    )
            })
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("timestamp", System.currentTimeMillis());
        response.put("service", "Demo Application");
        
        return ResponseEntity.ok(response);
    }
}
