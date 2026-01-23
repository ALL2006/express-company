package com.zpark.dao;

import com.zpark.pojo.SysUser;
import com.zpark.utils.DruidUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class UserDaoImpl implements UserDao{

   private QueryRunner qr = new QueryRunner(DruidUtils.getDataSource());

    @Override
    public SysUser login(String username, String password) throws SQLException {
        String sql = "SELECT * from sys_user WHERE username=? and password=?" ;
       SysUser sysUser = qr.query(sql,
                new BeanHandler<>(SysUser.class),
                username,
                password);
        return sysUser;
    }

    @Override
    public SysUser findUserById(Integer uid) throws SQLException {
        String sql = "SELECT * from sys_user WHERE id=?";
        return qr.query(sql, new BeanHandler<>(SysUser.class), uid);
    }

    @Override
    public void changePassword(Integer uid, String newpassword) throws SQLException {
        String sql = "UPDATE sys_user SET password=? WHERE id=?";
        qr.update(sql, newpassword, uid);
    }
}
