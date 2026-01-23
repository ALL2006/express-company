package com.zpark.service;

import com.zpark.dao.DeliveryDao;
import com.zpark.dao.DeliveryDaoImpl;
import com.zpark.pojo.Company;
import com.zpark.pojo.Delivery;

import java.sql.SQLException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DeliveryServiceImpl implements DeliveryService{

    private DeliveryDao deliveryDao = new DeliveryDaoImpl();
    private CompanyService companyService = new CompanyServiceImpl();
    @Override
    public List<Delivery> findAllDeliveryByUserId(Integer userId) throws SQLException {

        List<Delivery> deliveryList = deliveryDao.findAllDeliveryByUserId(userId);

        for (Delivery delivery : deliveryList) {
            Integer companyId = delivery.getCompanyId();
            Company company = companyService.findCompanyById(companyId);
            delivery.setCompany(company);
        }

        return deliveryList;
    }

    @Override
    public Integer addDelivery(Delivery delivery) throws SQLException {
        return deliveryDao.addDelivery(delivery);
    }

    @Override
    public Integer updateDelivery(Delivery delivery) throws SQLException {
        return deliveryDao.updateDelivery(delivery);
    }

    @Override
    public Integer deleteDelivery(Integer id) throws SQLException {
        return deliveryDao.deleteDelivery(id);
    }

    @Override
    public Delivery findDeliveryById(Integer id) throws SQLException {
        Delivery delivery = deliveryDao.findDeliveryById(id);
        if (delivery != null) {
            Company company = companyService.findCompanyById(delivery.getCompanyId());
            delivery.setCompany(company);
        }
        return delivery;
    }

    // 兼容旧版 Controller 的 Map 参数方法实现
    @Override
    public void addDelivery(Integer uid, Map<String, String[]> map) throws SQLException {
        deliveryDao.addDelivery(uid, map);
    }

    @Override
    public void updateDeliveryById(Integer uid, Map<String, String[]> map) throws SQLException {
        deliveryDao.updateDeliveryById(uid, map);
    }

    @Override
    public Map<String, Object> findDeliveryById(String id) throws SQLException {
        Delivery delivery = deliveryDao.findDeliveryById(Integer.valueOf(id));
        if (delivery != null) {
            Company company = companyService.findCompanyById(delivery.getCompanyId());
            delivery.setCompany(company);
        }
        Map<String, Object> result = new HashMap<>();
        if (delivery != null) {
            result.put("id", delivery.getId());
            result.put("deliveryName", delivery.getDeliveryName());
            result.put("companyId", delivery.getCompanyId());
            result.put("phone", delivery.getPhone());
            result.put("address", delivery.getAddress());
            result.put("sendTime", delivery.getSendTime());
            result.put("state", delivery.getState());
            result.put("company", delivery.getCompany());
        }
        return result;
    }

    @Override
    public void deleteDeliveryById(String id) throws SQLException {
        deliveryDao.deleteDelivery(Integer.valueOf(id));
    }
}
