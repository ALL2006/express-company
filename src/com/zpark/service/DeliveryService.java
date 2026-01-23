package com.zpark.service;

import com.zpark.pojo.Delivery;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface DeliveryService {
    List<Delivery> findAllDeliveryByUserId(Integer userId) throws SQLException;
    void addDelivery(Integer uid, Map<String, String[]> map) throws SQLException;
    void deleteDeliveryById(String id) throws SQLException;
    Map<String, Object> findDeliveryById(String id) throws SQLException;
    void updateDeliveryById(Integer uid,Map<String, String[]> map) throws SQLException;
}