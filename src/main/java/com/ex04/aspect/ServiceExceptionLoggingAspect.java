package com.ex04.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceExceptionLoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(ServiceExceptionLoggingAspect.class);

    @AfterThrowing(pointcut = "execution(* com.ex04.service..*(..))", throwing = "exception")
    public void logServiceException(JoinPoint joinPoint, Throwable exception) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();

        logger.error("[SECURE-LOG] class={}, method={}, exception={}, message={}",
                signature.getDeclaringType().getSimpleName(),
                signature.getName(),
                exception.getClass().getSimpleName(),
                exception.getMessage());
    }
}
