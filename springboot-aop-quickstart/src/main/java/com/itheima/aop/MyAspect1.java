package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Component
//@Aspect

public class MyAspect1 {
    @Pointcut("execution(* com.itheima.service.impl.*.*(..))")
    private void pt(){}


    //前置通知：在目标方法运行之前运行
    @Before("pt()")
    public void before(){
        log.info("before...");
    }


    //环绕通知：在目标方法运行之前和之后都运行
    @Around("pt()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        log.info("around... Before...");
        Object result = pjp.proceed();
        log.info("around... After...");
        return result;
    }

    //后置通知：在目标方法运行之后运行,无论是否出现异常都会运行
    @After("pt()")
    public void after(){
        log.info("after...");
    }

    //返回后通知：在目标方法正常返回后运行,如果出现异常则不运行
    @AfterReturning("pt()")
    public void afterReturning(){
        log.info("afterReturning...");
    }

    //异常后通知：在目标方法出现异常后运行,如果正常返回则不运行,只有出现异常才会运行
    @AfterThrowing("pt()")
    public void afterThrowing(){
        log.info("afterThrowing...");
    }

    //AfterReturning 和 AfterThrowing 是互斥的，不能同时使用

}
