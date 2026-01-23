package com.zpark.controller;

import com.zpark.pojo.Delivery;
import com.zpark.service.DeliveryService;
import com.zpark.service.DeliveryServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/delivery/update")
public class UpdateDeliveryController extends HttpServlet {

    private DeliveryService deliveryService = new DeliveryServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String idStr = request.getParameter("id");
        String deliveryName = request.getParameter("deliveryName");
        String companyIdStr = request.getParameter("companyId");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String sendTime = request.getParameter("sendTime");
        String stateStr = request.getParameter("state");

        try {
            Delivery delivery = new Delivery();
            delivery.setId(Integer.valueOf(idStr));
            delivery.setDeliveryName(deliveryName);
            delivery.setCompanyId(Integer.valueOf(companyIdStr));
            delivery.setPhone(phone);
            delivery.setAddress(address);
            delivery.setSendTime(sendTime);
            delivery.setState(Integer.valueOf(stateStr));

            deliveryService.updateDelivery(delivery);
            response.sendRedirect(request.getContextPath() + "/delivery/list");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }
}
