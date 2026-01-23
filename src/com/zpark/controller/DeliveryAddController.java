package com.zpark.controller;

import com.zpark.pojo.SysUser;
import com.zpark.service.DeliveryService;
import com.zpark.service.DeliveryServicelmpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

@WebServlet("/delivery/add")
public class DeliveryAddController extends HttpServlet {
    private DeliveryService deliveryService = new DeliveryServicelmpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1.解决相应和请求乱码
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        /*
          2.将当前登录的用户id获取出来
            因为添加记录的时候我们要知道是谁添加的
         */
        SysUser sysUser = (SysUser) req.getSession().getAttribute("user");
        Integer uid = sysUser.getId();
        //3.获取请求参数
        Map<String, String[]> map = req.getParameterMap();
        /*Set<Map.Entry<String, String[]>> set = map.entrySet();
        for (Map.Entry<String, String[]> entry : set) {
            System.out.println(entry.getKey()+":"+ Arrays.toString(entry.getValue()));
        }*/
        //4.将userid和页面提交过来的参数传递到service层
        try {
            deliveryService.addDelivery(uid,map);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        //5.重定向重新给查询快递信息功能发请求,重新查询
        resp.sendRedirect(req.getContextPath()+"/deliverylist/list");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}