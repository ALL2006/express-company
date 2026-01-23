package com.zpark.controller;

import com.zpark.pojo.Company;
import com.zpark.pojo.Delivery;
import com.zpark.pojo.SysUser;
import com.zpark.service.CompanyService;
import com.zpark.service.CompanyServiceImpl;
import com.zpark.service.DeliveryService;
import com.zpark.service.DeliveryServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/delivery/add")
public class AddDeliveryController extends HttpServlet {

    private DeliveryService deliveryService = new DeliveryServiceImpl();
    private CompanyService companyService = new CompanyServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            List<Company> companyList = companyService.findAllCompany();
            request.setAttribute("companyList", companyList);
            request.getRequestDispatcher("/add.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String deliveryName = request.getParameter("deliveryName");
        String companyIdStr = request.getParameter("companyId");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String sendTime = request.getParameter("sendTime");
        String stateStr = request.getParameter("state");

        SysUser sysUser = (SysUser) request.getSession().getAttribute("user");

        try {
            Delivery delivery = new Delivery();
            delivery.setDeliveryName(deliveryName);
            delivery.setCompanyId(Integer.valueOf(companyIdStr));
            delivery.setPhone(phone);
            delivery.setAddress(address);
            delivery.setSendTime(sendTime);
            delivery.setState(Integer.valueOf(stateStr));
            delivery.setUserId(sysUser.getId());

            deliveryService.addDelivery(delivery);
            response.sendRedirect(request.getContextPath() + "/delivery/list");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
