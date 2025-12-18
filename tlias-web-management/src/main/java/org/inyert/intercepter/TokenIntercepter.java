package org.inyert.intercepter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.inyert.utils.JwtUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


/*
令牌校验拦截器
 */
@Slf4j
//@Component
public class TokenIntercepter implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

            //1.获取请求路径
            String requestURI = request.getRequestURI();//URI：/login

            //2.判断是否是登录请求,是否为"/login",如果是登录请求,则放行
            if(requestURI.contains("/login")){
                log.info("登录请求，放行...");
                return true;
            }
            //3.获取请求头中的token
            String token = request.getHeader("token");
            log.info("获取请求头中的令牌：{}",token);
            //4.判断token是否存在，如果不存在返回错误信息，返回状态码401
            if(token == null || token.isEmpty()){
                log.info("令牌为空，相应401");
                response.setStatus(401);
                return false;
            }
            //5.令牌存在则解析令牌，如果校验失败，返回错误信息，返回状态码401
            try {
                JwtUtils.parseJwt(token);
            } catch (Exception e) {
                log.info("令牌非法，相应401");
                response.setStatus(401);
                return false;
            }
            //6.令牌校验成功，放行
            log.info("令牌合法，放行");
            return true;

    }
}
