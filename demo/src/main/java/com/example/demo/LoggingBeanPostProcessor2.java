package com.example.demo;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

/**
 * Logs only specific types of beans:
 * - @Controller
 * - @RestController
 * - @Service
 * - @Repository
 *
 * This makes logs cleaner (ignoring internal Spring beans).
 */
@Component
public class LoggingBeanPostProcessor2 implements BeanPostProcessor {

    private boolean isTargetBean(Object bean) {
        return AnnotationUtils.findAnnotation(bean.getClass(), Controller.class) != null ||
               AnnotationUtils.findAnnotation(bean.getClass(), RestController.class) != null ||
               AnnotationUtils.findAnnotation(bean.getClass(), Service.class) != null ||
               AnnotationUtils.findAnnotation(bean.getClass(), Repository.class) != null;
    }

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName)
            throws BeansException {

        if (isTargetBean(bean)) {
            System.out.println("🔵 BEFORE INIT → " + beanName + " (" + bean.getClass().getSimpleName() + ")");
        }

        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName)
            throws BeansException {

        if (isTargetBean(bean)) {
            System.out.println("🟢 AFTER INIT → " + beanName + " (" + bean.getClass().getSimpleName() + ")");
        }

        return bean;
    }
}


//Note: Comment out the file LoggingBeanPostProcessor