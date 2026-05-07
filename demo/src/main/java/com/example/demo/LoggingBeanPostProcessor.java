package com.example.demo;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

/**
 * Custom BeanPostProcessor that logs every bean
 * before and after initialization.
 *
 * This class gives deep insight into how Spring
 * creates and initializes beans.
 */
@Component
public class LoggingBeanPostProcessor implements BeanPostProcessor {

    /**
     * Called BEFORE @PostConstruct and before
     * InitializingBean.afterPropertiesSet()
     */
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName)
            throws BeansException {

        //System.out.println("🔵 BEFORE INIT → Bean: " + beanName + " | Class: " + bean.getClass().getName());
        return bean; // return bean (or proxy)
    }

    /**
     * Called AFTER @PostConstruct and after
     * InitializingBean.afterPropertiesSet()
     */
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName)
            throws BeansException {

        //System.out.println("🟢 AFTER INIT → Bean: " + beanName + " | Class: " + bean.getClass().getName());
        return bean; // return bean (or proxy)
    }
}

/*

# 🔥 **What This Class Does**

This processor logs every bean in your Spring Boot application:

```
🔵 BEFORE INIT → Bean: userService
🟢 AFTER INIT → Bean: userService
🔵 BEFORE INIT → Bean: dataSource
🟢 AFTER INIT → Bean: dataSource
🔵 BEFORE INIT → Bean: entityManagerFactory
🟢 AFTER INIT → Bean: entityManagerFactory
...
```

It even logs internal Spring beans — very useful for debugging.

---

# 🧠 **Execution Order with Your BeanLifeCycle Class**

When you combine:

* `BeanPostProcessor`
* `@PostConstruct`
* `InitializingBean.afterPropertiesSet()`

The execution order becomes:

```
🔵 postProcessBeforeInitialization()
🔥 @PostConstruct
⚙️ afterPropertiesSet()
🟢 postProcessAfterInitialization()
```

---

# 📘 **Full Lifecycle Order (Complete Picture)**

```
[ Bean Instantiation ]
       ↓
[ DI: @Autowired ]
       ↓
🔵 BeanPostProcessor.beforeInitialization()
       ↓
🔥 @PostConstruct
       ↓
⚙️ InitializingBean.afterPropertiesSet()
       ↓
🟢 BeanPostProcessor.afterInitialization()
       ↓
[ Bean Ready! ]
       ↓
🧹 @PreDestroy
       ↓
💥 DisposableBean.destroy()
```

This is the **actual internal sequence in Spring Boot**.

---

# 🧪 **Optional: Filter Only Your Beans**

If you don't want to log Spring’s internal beans, modify:

```java
if (beanName.startsWith("com.example")) {
    System.out.println("...");
}
```

---

# ⭐ Final Summary

* `BeanPostProcessor` gives you **control before and after initialization**
* Useful for debugging, monitoring, custom logic, or building frameworks
* Executes around `@PostConstruct` and `afterPropertiesSet()`
* Works for **every bean** in the Spring container
* Provides the deepest understanding of Spring bean lifecycle
 */