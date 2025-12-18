package com.itheima.aop;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
//@Aspect
@Component
public class RecordTimeAspect {
    @Around("execution(* com.itheima.service.impl.*.*(..))")//匹配所有service包下的所有方法
    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
        //获取开始时间
        long beginTime = System.currentTimeMillis();
        //执行目标方法
        Object result = pjp.proceed();
        //获取结束时间
        long endTime = System.currentTimeMillis();
        log.info("方法{}执行耗时：{}ms", pjp.getSignature() ,endTime - beginTime);
        return result;
    }
}
