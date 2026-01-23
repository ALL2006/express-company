package com.zpark.controller;

import com.zpark.pojo.Company;
import com.zpark.pojo.Delivery;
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

@WebServlet("/delivery/edit")
public class EditDeliveryController extends HttpServlet {

    private DeliveryService deliveryService = new DeliveryServiceImpl();
    private CompanyService companyService = new CompanyServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String idStr = request.getParameter("id");

        try {
            Delivery delivery = deliveryService.findDeliveryById(Integer.valueOf(idStr));
            List<Company> companyList = companyService.findAllCompany();

            request.setAttribute("delivery", delivery);
            request.setAttribute("companyList", companyList);
            request.getRequestDispatcher("/edit.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
