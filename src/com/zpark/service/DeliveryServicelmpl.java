package com.zpark.service;

import com.zpark.dao.DeliveryDao;
import com.zpark.dao.DeliveryDaolmpl;
import com.zpark.pojo.Company;
import com.zpark.pojo.Delivery;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DeliveryServicelmpl implements DeliveryService{
    private DeliveryDao deliveryDao = new DeliveryDaolmpl();
    private CompanyService companyService = new CompanyServicelmpl();
    @Override
    public List<Delivery> findAllDeliveryByUserId(Integer userId) throws SQLException {
        List<Company> companyList = companyService.findAllCompany();
        List<Delivery> deliveryList = deliveryDao.findAllDeliveryByUserId(userId);
        HashMap<Integer, Company> map = new HashMap<>();
        for (Company company : companyList) {
            map.put(company.getId(),company);
        }
        /*for (Delivery delivery : deliveryList) {
           Integer companyId = delivery.getCompanyId();
           Company company = companyService.findCompanyById(companyId);
           delivery.setCompany(company);
        }*/
        for (Delivery delivery : deliveryList) {
            delivery.setCompany(map.get(delivery.getCompanyId()));
        }
        return deliveryList;
    }
    @Override
    public void addDelivery(Integer uid, Map<String, String[]> map) throws SQLException {
        deliveryDao.addDelivery(uid,map);
    }
    @Override
    public void deleteDeliveryById(String id) throws SQLException {
        deliveryDao.deleteDeliveryById(id);
    }
    @Override
    public Map<String, Object> findDeliveryById(String id) throws SQLException {
        //由于修改页面中快递公司是下拉菜单,所以需要先查所有的快递公司
        List<Company> companyList = companyService.findAllCompany();
        Delivery delivery = deliveryDao.findDeliveryById(id);

        Map<String, Object> map = new HashMap<>();
        map.put("companyList", companyList);
        map.put("delivery",delivery);
        return map;
    }
    @Override
    public void updateDeliveryById(Integer uid,Map<String, String[]> map) throws SQLException {
        deliveryDao.updateDeliveryById(uid,map);
    }
}
