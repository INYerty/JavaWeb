package org.inyert.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;


//@WebFilter(urlPatterns = "/emps/*")//拦截所有请求
@Slf4j
public class XyzFilter implements Filter {

    //初始化方法，在服务器启动时运行，只运行一次。
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("init 初始化方法....");
    }

    //拦截到请求时之后执行，每次拦截都会执行
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        //放行前逻辑
        log.info("doFilter..放行前.. 拦截到请求，执行过滤....");
        //放行，让请求继续往下传播
        filterChain.doFilter(servletRequest,servletResponse);
        //放行后逻辑
        log.info("doFilter..放行后.. 拦截到请求，执行过滤....");

    }

    //销毁方法，在服务器关闭时运行，只运行一次。
    @Override
    public void destroy() {
        log.info("destroy 销毁方法....");
    }
}
