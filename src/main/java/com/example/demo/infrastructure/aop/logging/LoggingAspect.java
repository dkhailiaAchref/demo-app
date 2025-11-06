package com.example.demo.infrastructure.aop.logging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.HashMap;
import java.util.Map;

/**
 * Aspect for logging execution of service and repository Spring components.
 */
@Slf4j
@Aspect
@Component
public class LoggingAspect {

    private final ObjectMapper objectMapper;

    public LoggingAspect(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Pointcut that matches all Spring beans in the application's main packages.
     */
    @Around("execution(* com.example.demo.domain.service..*(..)) || " +
            "execution(* com.example.demo.infrastructure.api.controller..*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        
        // Get intercepted method details
        String className = methodSignature.getDeclaringType().getSimpleName();
        String methodName = methodSignature.getName();
        
        // Log method entry with parameters
        if (log.isDebugEnabled()) {
            log.debug("Enter: {}.{}() with argument[s] = {}", 
                className, methodName, getParameterMap(methodSignature, joinPoint.getArgs()));
        }
        
        try {
            // Execute the method and measure execution time
            StopWatch stopWatch = new StopWatch();
            stopWatch.start();
            
            Object result = joinPoint.proceed();
            
            stopWatch.stop();
            
            // Log method exit with return value
            if (log.isDebugEnabled()) {
                log.debug("Exit: {}.{}() with result = {} - Execution time: {} ms", 
                    className, methodName, toJsonString(result), stopWatch.getTotalTimeMillis());
            }
            
            return result;
        } catch (IllegalArgumentException e) {
            log.error("Illegal argument: {} in {}.{}()", 
                toJsonString(joinPoint.getArgs()), className, methodName);
            throw e;
        } catch (Exception e) {
            log.error("Exception in {}.{}() with cause = '{}' and exception = '{}'", 
                className, methodName, 
                e.getCause() != null ? e.getCause().getMessage() : "NULL", 
                e.getMessage(), e);
            throw e;
        }
    }
    
    /**
     * Create a map of parameter names and values for logging.
     */
    private Map<String, Object> getParameterMap(MethodSignature methodSignature, Object[] args) {
        Map<String, Object> parameters = new HashMap<>();
        String[] parameterNames = methodSignature.getParameterNames();
        
        if (parameterNames != null && parameterNames.length > 0) {
            for (int i = 0; i < parameterNames.length; i++) {
                parameters.put(parameterNames[i], args[i]);
            }
        }
        
        return parameters;
    }
    
    /**
     * Convert an object to JSON string for logging.
     */
    private String toJsonString(Object object) {
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            log.warn("Failed to convert object to JSON: {}", e.getMessage());
            return String.valueOf(object);
        }
    }
}
