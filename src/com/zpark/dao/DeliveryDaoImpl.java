package com.zpark.dao;

import com.zpark.pojo.Delivery;
import com.zpark.utils.DruidUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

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

    // 兼容旧版 Controller 的 Map 参数方法实现
    @Override
    public void addDelivery(Integer uid, Map<String, String[]> map) throws SQLException {
        Delivery delivery = new Delivery();
        delivery.setUserId(uid);
        if (map.get("deliveryName") != null) {
            delivery.setDeliveryName(map.get("deliveryName")[0]);
        }
        if (map.get("companyId") != null) {
            delivery.setCompanyId(Integer.valueOf(map.get("companyId")[0]));
        }
        if (map.get("phone") != null) {
            delivery.setPhone(map.get("phone")[0]);
        }
        if (map.get("address") != null) {
            delivery.setAddress(map.get("address")[0]);
        }
        if (map.get("sendTime") != null) {
            delivery.setSendTime(map.get("sendTime")[0]);
        }
        if (map.get("state") != null) {
            delivery.setState(Integer.valueOf(map.get("state")[0]));
        }
        addDelivery(delivery);
    }

    @Override
    public void updateDeliveryById(Integer uid, Map<String, String[]> map) throws SQLException {
        Delivery delivery = new Delivery();
        if (map.get("id") != null) {
            delivery.setId(Integer.valueOf(map.get("id")[0]));
        }
        delivery.setUserId(uid);
        if (map.get("deliveryName") != null) {
            delivery.setDeliveryName(map.get("deliveryName")[0]);
        }
        if (map.get("companyId") != null) {
            delivery.setCompanyId(Integer.valueOf(map.get("companyId")[0]));
        }
        if (map.get("phone") != null) {
            delivery.setPhone(map.get("phone")[0]);
        }
        if (map.get("address") != null) {
            delivery.setAddress(map.get("address")[0]);
        }
        if (map.get("sendTime") != null) {
            delivery.setSendTime(map.get("sendTime")[0]);
        }
        if (map.get("state") != null) {
            delivery.setState(Integer.valueOf(map.get("state")[0]));
        }
        updateDelivery(delivery);
    }
}
