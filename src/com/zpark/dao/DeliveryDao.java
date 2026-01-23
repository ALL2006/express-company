package com.zpark.dao;

import java.sql.SQLException;
import java.util.List;

import com.zpark.pojo.Delivery;

public interface DeliveryDao {
    List<Delivery> findAllDeliveryByUserId(Integer userId) throws SQLException;
    Integer addDelivery(Delivery delivery) throws SQLException;
    Integer deleteDelivery(Integer id) throws SQLException;
    Delivery findDeliveryById(Integer id) throws SQLException;
    Integer updateDelivery(Delivery delivery) throws SQLException;
}
