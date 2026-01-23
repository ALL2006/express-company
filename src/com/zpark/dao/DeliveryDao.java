package com.zpark.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.zpark.pojo.Delivery;

public interface DeliveryDao {
    List<Delivery> findAllDeliveryByUserId(Integer userId) throws SQLException;
    void addDelivery(Integer uid, Map<String, String[]> map) throws SQLException;
    void deleteDeliveryById(String id) throws SQLException;
    Delivery findDeliveryById(String id) throws SQLException;
    void updateDeliveryById(Integer uid,Map<String, String[]> map) throws SQLException;
}
