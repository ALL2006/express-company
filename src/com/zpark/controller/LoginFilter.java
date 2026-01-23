package com.zpark.controller;


import com.zpark.pojo.SysUser;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebFilter(urlPatterns = {"/delivery/*","/user/logout","/user/changepassword","/user/toPasswordPage"})
public class LoginFilter extends HttpFilter {

    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
        //从session里面获取用户对象。
        SysUser sysUser = (SysUser) request.getSession().getAttribute("user");
        if (sysUser==null){
            //没有登录
            response.sendRedirect(request.getContextPath()+"/login.html");
        }else{
            //如果登录了，方向当前请求。
            chain.doFilter(request, response);
        }

    }
}


