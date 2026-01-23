package com.zpark.controller;

import com.zpark.pojo.Company;
import com.zpark.pojo.Delivery;
import com.zpark.pojo.SysUser;
import com.zpark.service.CompanyService;
import com.zpark.service.CompanyServicelmpl;
import com.zpark.service.DeliveryService;
import com.zpark.service.DeliveryServicelmpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;


@WebServlet("/delivery/list")
public class DeliveryListController extends HttpServlet {

    private DeliveryService deliveryService = new DeliveryServicelmpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //1.设置请求参数编码格式
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            SysUser sysUser = (SysUser) request.getSession().getAttribute("user");
            List<Delivery> deliveryList = deliveryService.findAllDeliveryByUserId(sysUser.getId());
            // 要把快递数据发送给list.jsp 页面
            //list.jsp页面接受到数据进行展示
            // 把数据线封装到请求对象里面
            request.setAttribute("deliveryList",deliveryList);
            //请求转发到list.jsp业务
            request.getRequestDispatcher("/list.jsp").forward(request,response);
            System.out.println(deliveryList);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req,resp);
    }
}

