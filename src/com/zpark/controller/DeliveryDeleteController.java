package com.zpark.controller;

import com.zpark.service.DeliveryService;
import com.zpark.service.DeliveryServicelmpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/delivery/delete")
public class DeliveryDeleteController extends HttpServlet {
    private DeliveryService deliveryService = new DeliveryServicelmpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1.解决相应和请求乱码
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        try {
            //2.获取请求中发送过来的被删除的快递信息id
            String id = req.getParameter("id");
            System.out.println(id);
            //3.将id传递到service层
            deliveryService.deleteDeliveryById(id);
            //4.重定向到list.jsp,重新发请求,重新查询快递信息
            resp.sendRedirect(req.getContextPath()+"/delivery/list");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}