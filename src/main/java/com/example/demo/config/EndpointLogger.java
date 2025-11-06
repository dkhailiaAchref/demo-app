package com.example.demo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class EndpointLogger {

    private static final Logger log = LoggerFactory.getLogger(EndpointLogger.class);
    private final RequestMappingHandlerMapping requestMappingHandlerMapping;
    private final Set<String> publicEndpoints;

    public EndpointLogger(RequestMappingHandlerMapping requestMappingHandlerMapping,
                         Set<String> publicEndpoints) {
        this.requestMappingHandlerMapping = requestMappingHandlerMapping;
        this.publicEndpoints = publicEndpoints;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void logPublicEndpoints() {
        log.info("\n\n===== PUBLIC ENDPOINTS =====");
        
        Map<RequestMappingInfo, HandlerMethod> handlerMethods = 
            requestMappingHandlerMapping.getHandlerMethods();
            
        List<String> endpoints = new ArrayList<>();
        
        // First, log all the public endpoints from AppConstants
        log.info("\n--- Configured Public Endpoints (from AppConstants) ---");
        publicEndpoints.forEach(endpoint -> log.info("PUBLIC: {}", endpoint));
        log.info("\n--- Discovered Endpoints ---");
        
        // Then log all discovered endpoints and mark public ones
        handlerMethods.forEach((info, method) -> {
            if (info.getPatternsCondition() != null) {
                Set<String> patterns = info.getPatternsCondition().getPatterns();
                Set<String> methods = info.getMethodsCondition().getMethods().stream()
                    .map(Enum::name)
                    .collect(Collectors.toSet());
                
                if (methods.isEmpty()) {
                    methods = Set.of("ALL");
                }
                
                for (String pattern : patterns) {
                    boolean isPublic = isPublicEndpoint(pattern);
                    String status = isPublic ? "[PUBLIC] " : "[PROTECTED]";
                    
                    for (String methodName : methods) {
                        String endpoint = String.format("%-10s %-10s %s", 
                            methodName, 
                            status,
                            pattern);
                        endpoints.add(endpoint);
                    }
                }
            }
        });
        
        // Sort endpoints alphabetically
        endpoints.sort(String::compareTo);
        
        // Log each endpoint
        endpoints.forEach(log::info);
        
        log.info("\n===== END OF PUBLIC ENDPOINTS =====\n");
    }
    
    private boolean isPublicEndpoint(String path) {
        // Check for exact match or pattern match with wildcards
        return publicEndpoints.stream()
            .anyMatch(publicPath -> 
                path.equals(publicPath) || 
                matchesPattern(path, publicPath) ||
                path.startsWith("/v3/api-docs") ||
                path.startsWith("/swagger") ||
                path.startsWith("/api/swagger") ||
                path.startsWith("/api/h2-console")
            );
    }
    
    private boolean matchesPattern(String path, String pattern) {
        // Simple pattern matching for ** wildcard
        if (pattern.endsWith("/**")) {
            String base = pattern.substring(0, pattern.length() - 3);
            return path.startsWith(base);
        }
        return false;
    }
}
