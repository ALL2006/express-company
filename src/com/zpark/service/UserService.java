package com.zpark.service;

import com.zpark.pojo.SysUser;

import java.sql.SQLException;

public interface UserService {

    /**
     * 登录
     * @param username
     * @param password
     * @return 用户对象
     * @throws SQLException
     */
    SysUser login(String username, String password) throws SQLException;
    boolean changePassword(Integer uid,String password,String oldpassword, String newpassword) throws SQLException;
}
