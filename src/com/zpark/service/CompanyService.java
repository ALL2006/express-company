package com.zpark.service;

import com.zpark.pojo.Company;

import java.sql.SQLException;
import java.util.List;

public interface CompanyService {

    List<Company> findAllCompany() throws SQLException;
    Company findCompanyById(Integer id)throws SQLException;
}
