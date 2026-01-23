package com.zpark.service;

import com.zpark.dao.CompanyDao;
import com.zpark.dao.CompanyDaolmpl;
import com.zpark.pojo.Company;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class CompanyServicelmpl implements CompanyService{

    private CompanyDao companyDao = new CompanyDaolmpl();

    @Override
    public List<Company> findAllCompany() throws SQLException {
        return companyDao.findAllCompany();
    }

    @Override
    public Company findCompanyById(Integer id) throws SQLException {
        return companyDao.findCompanyById(id);
    }
}
