package com.zpark.dao;

import com.zpark.pojo.Company;

import java.sql.SQLException;
import java.util.List;

public interface CompanyDao {

    /**
     *   查询所有的公司名称
     * @return
     * @throws SQLException
     */
    List<Company> findAllCompany() throws SQLException;

    Company findCompanyById(Integer id)throws SQLException;
}
