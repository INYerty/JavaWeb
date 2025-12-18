package org.inyert.filter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.inyert.utils.CurrentHolder;
import org.inyert.utils.JwtUtils;

import java.io.IOException;
@WebFilter(urlPatterns = "/*")
@Slf4j
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //1.获取请求路径
        String requestURI = request.getRequestURI();//URI：/login

        //2.判断是否是登录请求,是否为"/login",如果是登录请求,则放行
        if(requestURI.contains("/login")){
            log.info("登录请求，放行...");
            filterChain.doFilter(request,response);
            return;
        }
        //3.获取请求头中的token
        String token = request.getHeader("token");
        log.info("获取请求头中的令牌：{}",token);
        //4.判断token是否存在，如果不存在返回错误信息，返回状态码401
        if(token == null || token.isEmpty()){
            log.info("令牌为空，相应401");
            response.setStatus(401);
            return;
        }
        //5.令牌存在则解析令牌，如果校验失败，返回错误信息，返回状态码401
        try {
            Claims claims = JwtUtils.parseJwt(token);
            Integer empId = Integer.valueOf(claims.get("id").toString());
            String usernameString = claims.get("username").toString();
            CurrentHolder.setCurrentId(empId);
            CurrentHolder.setCurrentName(usernameString);
            log.info("当前用户id为：{},将其存入ThreadLocal",empId);
            log.info("当前用户名为：{},将其存入ThreadLocal",usernameString);
        } catch (Exception e) {
            log.info("令牌非法，相应401");
            response.setStatus(401);
            return;
        }
        //6.令牌校验成功，放行
        log.info("令牌合法，放行");
        filterChain.doFilter(request,response);
        //7.请求处理完毕，移除当前用户id,删除ThreadLocal中的数据：一定是放行之后再删除
        CurrentHolder.remove();
        return;
    }
}
