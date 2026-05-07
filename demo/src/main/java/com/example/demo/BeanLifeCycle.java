package com.example.demo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

/**
 * Demonstrates the full Spring Bean lifecycle using:
 * - @PostConstruct
 * - afterPropertiesSet()
 * - @PreDestroy
 * - destroy()
 *
 * This bean prints logs during initialization and destruction stages.
 */
@Component
public class BeanLifeCycle implements InitializingBean, DisposableBean {

    /**
     * Called immediately after the bean is constructed
     * and dependencies are injected.
     *
     * Runs BEFORE afterPropertiesSet()
     */
    @PostConstruct
    public void init() {
        System.out.println("🔥 @PostConstruct: Bean initialization logic executed");
    }

    /**
     * Called by Spring once all properties and dependencies
     * have been set. This is part of the InitializingBean interface.
     *
     * Runs AFTER @PostConstruct
     */
    @Override
    public void afterPropertiesSet() {
        System.out.println("⚙️ afterPropertiesSet(): Additional initialization logic executed");
    }

    /**
     * Called right BEFORE bean destruction.
     * Runs BEFORE the destroy() method.
     */
    @PreDestroy
    public void cleanup() {
        System.out.println("🧹 @PreDestroy: Cleanup logic executed");
    }

    /**
     * Called by Spring when the application context is shutting down.
     * Part of the DisposableBean interface.
     *
     * Runs AFTER @PreDestroy
     */
    @Override
    public void destroy() {
        System.out.println("💥 destroy(): Final destruction logic executed");
    }
}

