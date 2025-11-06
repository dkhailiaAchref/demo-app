package com.example.demo.common;

/**
 * Application-wide constants.
 */
public final class AppConstants {

    private AppConstants() {
        // Private constructor to prevent instantiation
    }

    // API related constants
    public static final String API_BASE_PATH = "/api";
    public static final String API_VERSION_1 = "/v1";
    public static final String ALL_ENDPOINTS = "/**";
    
    // Security related constants
    public static final String[] PUBLIC_ENDPOINTS = {
        // Authentication
        "/api/v1/auth/**",
        
        // Swagger UI
        "/swagger-ui/**",
        "/swagger-ui.html",
        "/swagger-ui",
        "/swagger-resources/**",
        "/swagger-resources",
        "/v3/api-docs/**",
        "/v3/api-docs",
        "/v2/api-docs",
        "/webjars/**",
        "/configuration/**",
        "/configuration/security",
        "/configuration/ui",
        
        // H2 Console
        "/api/h2-console/**",
        "/h2-console/**", // Keep both for backward compatibility
        
        // Actuator
        "/actuator/**"
    };
    
    public static final String[] ADMIN_ENDPOINTS = {
        "/api/v1/admin/**"
    };
    
    // JWT related constants
    public static final String TOKEN_HEADER = "Authorization";
    public static final String TOKEN_PREFIX = "Bearer ";
    
    // Date/Time format
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String TIMEZONE = "UTC";
    
    // Validation messages
    public static final String NOT_BLANK_MSG = "must not be blank";
    public static final String EMAIL_MSG = "must be a valid email address";
    public static final String SIZE_MSG = "size must be between {min} and {max}";
    
    // Cache names
    public static final String CACHE_USERS = "users";
    public static final String CACHE_PRODUCTS = "products";
    
    // Roles
    public static final String ROLE_USER = "ROLE_USER";
    public static final String ROLE_ADMIN = "ROLE_ADMIN";
    
    // Pagination
    public static final String DEFAULT_PAGE_NUMBER = "0";
    public static final String DEFAULT_PAGE_SIZE = "10";
    public static final String DEFAULT_SORT_BY = "id";
    public static final String DEFAULT_SORT_DIRECTION = "asc";
}
