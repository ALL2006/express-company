package com.zpark.controller;

import com.zpark.pojo.SysUser;
import com.zpark.service.UserService;
import com.zpark.service.UserServicelmpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/user/changepassword")
public class UserChangePasswordController extends HttpServlet {
    private UserService userService = new UserServicelmpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setCharacterEncoding("UTF-8");
            response.setContentType("text/html;charset=UTF-8");
            //将当前登录的用户密码获取出来
            SysUser sysUser = (SysUser) request.getSession().getAttribute("user");
            Integer uid = sysUser.getId();
            String oldpassword = sysUser.getPassword();
            //页面上输入的原始密码
            String password = request.getParameter("password");
            String newpassword = request.getParameter("newpassword");

            boolean flag = userService.changePassword(uid,password,oldpassword,newpassword);
            //判断将来如果flag为true,在页面展示"修改密码成功",否则展示"修改密码失败"
            if (flag == true) {
                request.setAttribute("message", "修改密码成功");
                request.getRequestDispatcher("/password.jsp").forward(request, response);
            } else {
                request.setAttribute("message", "修改密码失败");
                request.getRequestDispatcher("/password.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
