package com.zpark.dao;

import com.zpark.pojo.Company;
import com.zpark.utils.DruidUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class CompanyDaolmpl  implements CompanyDao{

    private QueryRunner qr = new QueryRunner(DruidUtils.getDataSource());

    @Override
    public List<Company> findAllCompany() throws SQLException {
        String sql = "SELECT id,company_name as companyName from sys_company";

        List<Company> list =  qr.query(sql,
                new BeanListHandler<Company>(Company.class));
        return list;
    }

    @Override
    public Company findCompanyById(Integer id) throws SQLException {
        String sql = "SELECT id,company_name as companyName from sys_company WHERE id=?";
        Company company = qr.query(sql,
                new BeanHandler<>(Company.class),
                id);
        return company;
    }
}
