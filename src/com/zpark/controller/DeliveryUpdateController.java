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
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

@WebServlet("/delivery/update")
public class DeliveryUpdateController extends HttpServlet {
    private DeliveryService deliveryService = new DeliveryServicelmpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        try {
            //获取当前登录的用户id
            SysUser sysUser = (SysUser) req.getSession().getAttribute("user");
            Integer uid = sysUser.getId();
            System.out.println(uid);
            //2.获取请求参数
            Map<String, String[]> map = req.getParameterMap();
            Set<Map.Entry<String, String[]>> set = map.entrySet();
            for (Map.Entry<String, String[]> entry : set) {
                System.out.println(entry.getKey()+":"+ Arrays.toString(entry.getValue()));
            }
            deliveryService.updateDeliveryById(uid,map);
            resp.sendRedirect(req.getContextPath()+"/delivery/list");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}

