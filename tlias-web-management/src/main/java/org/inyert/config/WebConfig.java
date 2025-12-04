package org.inyert.config;

import org.inyert.intercepter.DemoIntercepter;
import org.inyert.intercepter.TokenIntercepter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

/*    @Autowired
    private DemoIntercepter demoIntercepter;//拦截器*/

/*    @Autowired
    private TokenIntercepter tokenIntercepter;*/
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //拦截所有请求,excludePathPatterns("/login")不拦截登录请求
        // "/*"是匹配一级路径(/depts,/emps等,不能/emp/1)，"/**"是匹配所有路径
        //   "/depts/*"是指 /depts/1,/depts/2,/depts/3，不能拦截 /depts/1/2 或者/depts
        // "/depts/**"是指 /depts/1,/depts/2,/depts/3,/depts/1/2,/depts/1/2/3不能是/emps/1

/*        registry.addInterceptor(demoIntercepter).addPathPatterns("/**");*/


    /*    registry.addInterceptor(tokenIntercepter).addPathPatterns("/*")
                .excludePathPatterns("/login");*/

    }
}
