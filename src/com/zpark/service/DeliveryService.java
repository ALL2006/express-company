package com.zpark.service;

import com.zpark.pojo.Delivery;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface DeliveryService {
    List<Delivery> findAllDeliveryByUserId(Integer userId) throws SQLException;
    Integer addDelivery(Delivery delivery) throws SQLException;
    Integer deleteDelivery(Integer id) throws SQLException;
    Delivery findDeliveryById(Integer id) throws SQLException;
    Integer updateDelivery(Delivery delivery) throws SQLException;

    // 兼容旧版 Controller 的 Map 参数方法
    void addDelivery(Integer uid, Map<String, String[]> map) throws SQLException;
    void updateDeliveryById(Integer uid, Map<String, String[]> map) throws SQLException;
    Map<String, Object> findDeliveryById(String id) throws SQLException;
    void deleteDeliveryById(String id) throws SQLException;
}