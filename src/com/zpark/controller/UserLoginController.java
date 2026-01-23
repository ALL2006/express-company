package com.zpark.controller;

import com.zpark.pojo.SysUser;
import com.zpark.service.UserService;
import com.zpark.service.UserServicelmpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
//   /delivery/delivery/list
@WebServlet("/user/login")
public class UserLoginController extends HttpServlet {

    private UserService userService = new UserServicelmpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 业务代码写在doGet
        //点击登录需要把页面上的用户名 和 密码传到doGet方法里面。
        //1.设置请求参数编码格式
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        //2.获取请求参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            SysUser sysUser = userService.login(username, password);
            //如果从数据库查询到这个用户，登录成功了，成功后跳转到index.html
            //如果从数据库查询失败，没有这个用户。 sysUser对象为null。
            if (sysUser==null){
                //没有这个用户，跳转到login.html页面。
                // 动态资源 请求 静态资源，是不需要上下文路径的。  请求转发到XXXX页面。
                request.getRequestDispatcher("/login.html").forward(request,response);
            }else {
                //登录成功，保存用户对象到session中。
                request.getSession().setAttribute("user",sysUser);
                //登录成功，跳转到index.html
                request.getRequestDispatcher("/index.jsp").forward(request,response);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req,resp);
    }
}


