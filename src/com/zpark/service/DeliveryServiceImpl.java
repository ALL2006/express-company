package com.zpark.service;

import com.zpark.dao.DeliveryDao;
import com.zpark.dao.DeliveryDaoImpl;
import com.zpark.pojo.Company;
import com.zpark.pojo.Delivery;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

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
}
