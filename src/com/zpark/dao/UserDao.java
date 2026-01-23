package com.zpark.dao;

import com.zpark.pojo.SysUser;

import java.sql.SQLException;

public interface UserDao {
    /**
     * 通过用户名和密码登录
     * @param username
     * @param password
     * @return 用户对象
     */
    SysUser login(String username,String password) throws SQLException;
    /**
     * 根据id查询用户
     * @param uid
     * @return
     */
    SysUser findUserById(Integer uid) throws SQLException;

    /**
     * 修改用户密码
     * @param uid
     * @param newpassword
     */
    void changePassword(Integer uid, String newpassword) throws SQLException;
}
