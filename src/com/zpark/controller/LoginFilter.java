package com.zpark.controller;


import com.zpark.pojo.SysUser;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebFilter(urlPatterns = {"/delivery/*","/user/logout","/user/changepassword","/user/toPasswordPage"})
public class LoginFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        //从session里面获取用户对象。
        SysUser sysUser = (SysUser) req.getSession().getAttribute("user");
        if (sysUser==null){
            //没有登录
            resp.sendRedirect(req.getContextPath()+"/login.html");
        }else{
            //如果登录了，方向当前请求。
            chain.doFilter(request, response);
        }
    }

    @Override
    public void destroy() {
    }
}


