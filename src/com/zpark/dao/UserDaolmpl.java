package com.zpark.dao;

import com.zpark.pojo.SysUser;
import com.zpark.utils.DruidUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class UserDaolmpl implements UserDao{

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
    /**
     * 根据用户id查询用户
     * @param uid
     * @return
     * @throws SQLException
     */
    @Override
    public SysUser findUserById(Integer uid) throws SQLException {
        String sql = "select id,username,password,nickname from sys_user where id = ?";
        SysUser sysUser = qr.query(sql, new BeanHandler<>(SysUser.class), uid);
        return sysUser;
    }

    /**
     * 修改用户密码
     * @param uid
     * @param newpassword
     */
    @Override
    public void changePassword(Integer uid, String newpassword) throws SQLException {
        String sql = "update sys_user set password = ? where id = ?";
        qr.update(sql,newpassword,uid);
    }
}
