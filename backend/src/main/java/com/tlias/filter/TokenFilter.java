package com.tlias.filter;

import com.tlias.utils.CurrentHolder;
import com.tlias.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebFilter("/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        //1.获取请求路径
        String path = request.getServletPath();
        //2.判断请求路径是否为登录路径，如果路径中包含login，则是登录路径，则放行
        if (path.contains("login")) {
            log.info("TokenFilter检测到此请求为登录路径，放行");
            filterChain.doFilter(request, response);
            return;
        }
        //3.获取请求头中的token
        String token = request.getHeader("token");
        //4.判断token是否为空，如果为空，则返回错误信息（401状态码），如果不为空，则进行解析，解析成功则放行，解析失败则提示用户登录
        if (token == null|| token.isEmpty()) {
            log.info("TokenFilter检测到此请求没有token，返回错误信息");
            response.setStatus(401);
            return;
        }

        log.info("TokenFilter检测到此请求有token，进行解析");

        try {
            Claims claims = JwtUtils.parseToken(token);
            Integer empId = Integer.valueOf(claims.get("id").toString());

            log.info("TokenFilter检测到当前用户id为: {}", empId);
            CurrentHolder.setCurrentId(empId);
            // 如果解析成功，继续处理

        } catch (Exception e) {
            // 捕获所有解析相关的异常（过期、无效、格式错误等）
            log.info("TokenFilter检测到此请求的token解析失败: {}", e.getMessage());
            response.setStatus(401);
        }

        log.info("TokenFilter检测到此请求的token解析成功，放行");
        filterChain.doFilter(request, response);

        CurrentHolder.remove();

        return;
    }


}
