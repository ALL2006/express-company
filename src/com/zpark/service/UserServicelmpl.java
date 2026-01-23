package com.zpark.service;

import com.zpark.dao.UserDao;
import com.zpark.dao.UserDaolmpl;
import com.zpark.pojo.SysUser;
import com.zpark.utils.MD5Utils;

import java.sql.SQLException;

public class UserServicelmpl implements UserService{

    private UserDao userDao = new UserDaolmpl();

    @Override
    public SysUser login(String username, String password) throws SQLException {
        // 数据库中的密码是密文
        //  password 是一个明文密码 123456
        // 把password变成对象的密文
        //对password明文密码就行加密
        String newPassowrd = MD5Utils.encrypt(password);
        SysUser sysUser = userDao.login(username, newPassowrd);
        return sysUser;
    }
    @Override
    public boolean changePassword(Integer uid, String password, String oldpassword, String newpassword) throws SQLException {
        password = MD5Utils.encrypt(password);
        if (password.equals(oldpassword)) {
            userDao.changePassword(uid,MD5Utils.encrypt(newpassword));
            return true;
        }
        return false;
    }
}

