package com.zpark.dao;

import com.zpark.pojo.Delivery;
import com.zpark.utils.DruidUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class DeliveryDaolmpl implements DeliveryDao {
    private QueryRunner qr = new QueryRunner(DruidUtils.getDataSource());
    @Override
    public List<Delivery> findAllDeliveryByUserId(Integer userId) throws SQLException {
        String sql = "SELECT id,delivery_name deliveryName,user_id userId,company_id companyId,phone,address,send_time sendTime,state FROM sys_delivery WHERE user_id=?";
        List<Delivery> list = qr.query(sql,
                new BeanListHandler<Delivery>(Delivery.class),
                userId);
        return list;
    }
    @Override
    public void addDelivery(Integer uid, Map<String, String[]> map) throws SQLException {
        String sql = "insert into sys_delivery values (null,?,?,?,?,?,?,?)";
        qr.update(sql,map.get("deliveryName")[0],uid,map.get("companyId")[0],map.get("phone")[0],
                map.get("address")[0],map.get("sendTime")[0],map.get("state")[0]);
    }
    @Override
    public void deleteDeliveryById(String id) throws SQLException {
        String sql = "delete from sys_delivery where id = ?";
        qr.update(sql,id);
    }
    @Override
    public Delivery findDeliveryById(String id) throws SQLException {
        String sql = "select id id,delivery_name deliveryName,user_id userId,company_id companyId,phone phone,address address,send_time sendTime,state state from sys_delivery where id = ?";
        Delivery delivery = qr.query(sql, new BeanHandler<Delivery>(Delivery.class), id);
        return delivery;
    }
    @Override
    public void updateDeliveryById(Integer uid, Map<String, String[]> map) throws SQLException {
        String sql = "update sys_delivery set delivery_name = ? , user_id = ? , company_id = ? , phone = ? , address = ? , send_time = ? , state = ? where id = ?";
        qr.update(sql, map.get("deliveryName")[0],
                uid,
                map.get("companyId")[0],
                map.get("phone")[0],
                map.get("address")[0],
                map.get("sendTime")[0],
                map.get("state")[0],
                map.get("id")[0]);

    }
}

