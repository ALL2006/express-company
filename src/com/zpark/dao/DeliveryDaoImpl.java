package com.zpark.dao;

import com.zpark.pojo.Delivery;
import com.zpark.utils.DruidUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class DeliveryDaoImpl implements DeliveryDao{

    private QueryRunner qr = new QueryRunner(DruidUtils.getDataSource());

    @Override
    public List<Delivery> findAllDeliveryByUserId(Integer userId) throws SQLException {
        String sql = "SELECT id,delivery_name deliveryName,user_id userId,company_id companyId,phone,address,send_time sendTime,state from sys_delivery WHERE user_id=?";
        List<Delivery> list = qr.query(sql,
                new BeanListHandler<>(Delivery.class),
                userId);
        return list;
    }

    @Override
    public Integer addDelivery(Delivery delivery) throws SQLException {
        String sql = "INSERT INTO sys_delivery (delivery_name,user_id,company_id,phone,address,send_time,state) VALUES (?,?,?,?,?,?,?)";
        return qr.update(sql,
                delivery.getDeliveryName(),
                delivery.getUserId(),
                delivery.getCompanyId(),
                delivery.getPhone(),
                delivery.getAddress(),
                delivery.getSendTime(),
                delivery.getState());
    }

    @Override
    public Integer updateDelivery(Delivery delivery) throws SQLException {
        String sql = "UPDATE sys_delivery SET delivery_name=?,company_id=?,phone=?,address=?,send_time=?,state=? WHERE id=?";
        return qr.update(sql,
                delivery.getDeliveryName(),
                delivery.getCompanyId(),
                delivery.getPhone(),
                delivery.getAddress(),
                delivery.getSendTime(),
                delivery.getState(),
                delivery.getId());
    }

    @Override
    public Integer deleteDelivery(Integer id) throws SQLException {
        String sql = "DELETE FROM sys_delivery WHERE id=?";
        return qr.update(sql, id);
    }

    @Override
    public Delivery findDeliveryById(Integer id) throws SQLException {
        String sql = "SELECT id,delivery_name deliveryName,user_id userId,company_id companyId,phone,address,send_time sendTime,state FROM sys_delivery WHERE id=?";
        return qr.query(sql, new BeanHandler<>(Delivery.class), id);
    }
}
