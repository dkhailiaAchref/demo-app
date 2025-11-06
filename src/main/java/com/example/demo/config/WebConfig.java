package com.example.demo.config;

import com.example.demo.common.AppConstants;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Configuration
public class WebConfig {

    @Bean
    public Set<String> publicEndpoints() {
        return Set.of(AppConstants.PUBLIC_ENDPOINTS);
    }
}
