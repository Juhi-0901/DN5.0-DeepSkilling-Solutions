package com.library.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Around("execution(* com.library.service..*(..))")
    public Object logExecutionTime(ProceedingJoinPoint jp) throws Throwable {
        long start = System.nanoTime();
        try {
            return jp.proceed();
        } finally {
            long micros = (System.nanoTime() - start) / 1_000;
            log.info("{}.{}() executed in {} us",
                    jp.getSignature().getDeclaringType().getSimpleName(),
                    jp.getSignature().getName(), micros);
        }
    }
}
