package com.example.demo.infrastructure.aop.logging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/**
 * Aspect for logging all REST controller endpoints.
 * Logs request details, headers, parameters, and response details.
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class ControllerLoggingAspect {

    private final ObjectMapper objectMapper;

    /**
     * Pointcut that matches all REST controller endpoints.
     */
    @Around("@within(org.springframework.web.bind.annotation.RestController) || " +
            "@within(org.springframework.stereotype.Controller)")
    public Object logController(ProceedingJoinPoint joinPoint) throws Throwable {
        // Get request information
        HttpServletRequest request = getCurrentHttpRequest();
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        String className = methodSignature.getDeclaringType().getSimpleName();
        String methodName = methodSignature.getName();
        
        // Log request details
        logRequest(request, className, methodName, joinPoint.getArgs());
        
        // Execute the controller method and measure execution time
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        
        try {
            Object result = joinPoint.proceed();
            stopWatch.stop();
            
            // Log response details
            logResponse(className, methodName, result, stopWatch.getTotalTimeMillis());
            return result;
            
        } catch (Exception e) {
            stopWatch.stop();
            logError(className, methodName, e, stopWatch.getTotalTimeMillis());
            throw e;
        }
    }
    
    private void logRequest(HttpServletRequest request, String className, String methodName, Object[] args) {
        if (log.isInfoEnabled()) {
            Map<String, Object> requestInfo = new HashMap<>();
            requestInfo.put("endpoint", request.getMethod() + " " + request.getRequestURI());
            requestInfo.put("client", request.getRemoteAddr());
            requestInfo.put("headers", getRequestHeaders(request));
            
            if (args != null && args.length > 0) {
                requestInfo.put("parameters", getMethodParameters(methodName, args));
            }
            
            try {
                log.info("API Request - {} - {}.{} - {}", 
                    request.getMethod(), 
                    className, 
                    methodName, 
                    objectMapper.writeValueAsString(requestInfo));
            } catch (JsonProcessingException e) {
                log.warn("Failed to serialize request info: {}", e.getMessage());
            }
        }
    }
    
    private void logResponse(String className, String methodName, Object result, long executionTime) {
        if (log.isInfoEnabled()) {
            try {
                String responseBody = result instanceof ResponseEntity ? 
                    objectMapper.writeValueAsString(((ResponseEntity<?>) result).getBody()) : 
                    objectMapper.writeValueAsString(result);
                
                log.info("API Response - {}.{} - Status: {} - Time: {}ms - Response: {}",
                    className,
                    methodName,
                    result instanceof ResponseEntity ? ((ResponseEntity<?>) result).getStatusCode() : "200",
                    executionTime,
                    responseBody);
            } catch (JsonProcessingException e) {
                log.warn("Failed to serialize response: {}", e.getMessage());
            }
        }
    }
    
    private void logError(String className, String methodName, Exception e, long executionTime) {
        log.error("API Error - {}.{} - Error: {} - Time: {}ms - Exception: {}",
            className,
            methodName,
            e.getMessage(),
            executionTime,
            e.getClass().getSimpleName(),
            e);
    }
    
    private Map<String, String> getRequestHeaders(HttpServletRequest request) {
        Map<String, String> headers = new HashMap<>();
        Enumeration<String> headerNames = request.getHeaderNames();
        
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            headers.put(headerName, request.getHeader(headerName));
        }
        
        return headers;
    }
    
    private Map<String, Object> getMethodParameters(String methodName, Object[] args) {
        Map<String, Object> parameters = new HashMap<>();
        
        // Simple parameter logging - for complex objects, we'll just log the class name
        for (int i = 0; i < args.length; i++) {
            Object arg = args[i];
            if (arg != null && !isBasicType(arg)) {
                parameters.put("param" + i, arg.getClass().getSimpleName() + " (" + arg + ")");
            } else {
                parameters.put("param" + i, arg);
            }
        }
        
        return parameters;
    }
    
    private boolean isBasicType(Object obj) {
        return obj instanceof String || 
               obj instanceof Number || 
               obj instanceof Boolean ||
               obj instanceof Character ||
               obj instanceof Enum;
    }
    
    private HttpServletRequest getCurrentHttpRequest() {
        return ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
    }
}
