package com.example.demo.infrastructure.aop;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * Configuration class for AOP.
 * Enables AspectJ's @AspectJ support with Spring AOP.
 */
@Configuration
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class AopConfig {
    // AOP configuration is enabled via annotations
}
