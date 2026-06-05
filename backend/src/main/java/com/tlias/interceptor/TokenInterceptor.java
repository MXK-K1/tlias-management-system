package com.tlias.interceptor;

import com.tlias.utils.CurrentHolder;
import com.tlias.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
//@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

//        //1.获取请求路径
//        String path = request.getRequestURI();
//        //2.判断请求路径是否为登录接口，如果是登录接口，则直接放行
//        if (path.contains("/login")) {
//            log.info("TokenInterceptor检测到此请求为登录接口，放行");
//            return true;
//        }

        //3.若不是登录接口，则获取请求头中的token
        String token = request.getHeader("token");
        //4.判断token是否为空，如果为空，则返回错误信息（401状态码），如果不为空，则进行解析，解析成功则放行，解析失败则提示用户登录
        if (token == null|| token.isEmpty()) {
            log.info("TokenInterceptor检测到此请求没有token，返回错误信息");
            response.setStatus(401);
            return false;
        }
        try {
            Claims claims = JwtUtils.parseToken(token);
            Integer empId = Integer.valueOf(claims.get("id").toString());

            log.info("TokenFilter检测到当前用户id为: {}", empId);

            CurrentHolder.setCurrentId(empId);
            // 如果解析成功，继续处理
        } catch (Exception e) {
            // 捕获所有解析相关的异常（过期、无效、格式错误等）
            log.info("TokenInterceptor检测到此请求的token解析失败: {}", e.getMessage());
            response.setStatus(401);
            return false;
        }

        log.info("TokenInterceptor检测到此请求的token解析成功，放行");

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 确保在请求处理完成后，当前线程中的用户ID被清除
        CurrentHolder.remove();
    }
}
