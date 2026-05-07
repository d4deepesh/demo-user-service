package com.example.demo.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    // Advice to be executed before the methods in the specified package
    // @Before: Indicates that this advice will be executed before the specified join points
    // "execution(* com.actuator.actuator.controllers.*.*(..))": Pointcut expression
    //  - execution: Specifies join points based on method execution
    //  - (* com.actuator.actuator.controllers.*.*(..)): Method signature pattern
    //      - *: Any return type
    //      - com.actuator.actuator.controllers: Package name
    //      - *.*: Any class and any method within the specified package
    //      - (..): Any number of arguments of any type
    @Before("execution(* com.example.demo.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("➡️ Starting method: " + joinPoint.getSignature());
        System.out.println("   Arguments: " + Arrays.toString(joinPoint.getArgs()));
    }


    // Advice to be executed after the methods in the specified package return successfully
    // @AfterReturning: Indicates that this advice will be executed after the method returns successfully
    // pointcut: Pointcut expression specifying the join points
    // returning: The name of the parameter in the advice method that will hold the returned value
    @AfterReturning(
            pointcut = "execution(* com.example.demo.service.*.*(..))",
            returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        System.out.println("✔️ Method completed: " + joinPoint.getSignature());
        System.out.println("   Returned: " + result);
    }


    // EXCEPTION LOGGING → catch & log any exception thrown from service layer
    @AfterThrowing(pointcut = "execution(* com.example.demo.exception.*.*(..))", throwing = "ex")
    public void logExceptions(JoinPoint joinPoint, Exception ex) {
        System.out.println("❌ Exception in: " + joinPoint.getSignature());
        System.out.println("   Cause: " + ex.getMessage());
    }

    // Advice to be executed around the methods in the specified package
    // @Around: Indicates that this advice will be executed around the specified join points
    // The advice method can control when and if the target method is called
    @Around("execution(* com.example.demo.service.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("➡️ Entering: " + joinPoint.getSignature());

        try {
            Object result = joinPoint.proceed(); // execute actual service method
            long time = System.currentTimeMillis() - start;

            System.out.println("✔️ Completed: " + joinPoint.getSignature());
            System.out.println("⏱ Execution Time: " + time + " ms");

            return result;

        } catch (Exception ex) {
            System.out.println("❌ Exception in: " + joinPoint.getSignature());
            System.out.println("   Message: " + ex.getMessage());
            throw ex;
        }
    }
}
