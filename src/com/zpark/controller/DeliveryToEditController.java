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
import java.util.Map;

@WebServlet("/delivery/huixian")
public class DeliveryToEditController extends HttpServlet {
    private DeliveryService deliveryService = new DeliveryServicelmpl();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        try {
            //2.获取请求参数中的id
            String id = request.getParameter("id");
            //3.根据id查询对应被修改的快递信息
            Map<String, Object> map = deliveryService.findDeliveryById(id);
            //4.将查询出来的快递信息对象存放到请求域中
            request.setAttribute("map", map);
            //5.请求转发到edit.jsp页面上
            request.getRequestDispatcher("/edit.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}

