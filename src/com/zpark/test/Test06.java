package com.zpark.test;

import com.zpark.pojo.Delivery;
import com.zpark.service.DeliveryService;
import com.zpark.service.DeliveryServicelmpl;

import java.sql.SQLException;
import java.util.List;

public class Test06 {
    public static void main(String[] args) throws SQLException {

        DeliveryService deliveryService = new DeliveryServicelmpl();
        List<Delivery> deliveryList = deliveryService.findAllDeliveryByUserId(1);
        System.out.println(deliveryList);

    }
}
