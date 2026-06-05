package com.tlias.filter;


import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

//@WebFilter("/*")
@Slf4j
public class DemoFilter implements Filter {
//    初始化方法，在服务器启动时执行一次
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("DemoFilter初始化");
        Filter.super.init(filterConfig);
    }
//拦截到请求时执行
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        log.info("DemoFilter执行");
    }
//销毁方法，在服务器关闭时执行一次
    @Override
    public void destroy() {
        log.info("DemoFilter销毁");
        Filter.super.destroy();
    }
}
