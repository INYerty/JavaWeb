package org.inyert.utils;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class RecordTimeAspect {
    @Around("execution(* org.inyert.service.impl.*.*(..))")//匹配所有service包下的所有方法
    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
        long beginTime = System.currentTimeMillis();
        Object result = pjp.proceed();//执行目标方法
        long endTime = System.currentTimeMillis();
        log.info("方法执行耗时：{}ms", endTime - beginTime);
        return result;
    }
}
