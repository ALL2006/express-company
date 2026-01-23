package com.zpark.service;

import com.zpark.dao.UserDao;
import com.zpark.dao.UserDaoImpl;
import com.zpark.pojo.SysUser;
import com.zpark.utils.MD5Utils;

import java.sql.SQLException;

public class UserServiceImpl implements UserService{

    private UserDao userDao = new UserDaoImpl();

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
        SysUser sysUser = userDao.findUserById(uid);
        if (sysUser == null) {
            return false;
        }
        // 验证旧密码是否正确
        String oldPasswordMd5 = MD5Utils.encrypt(oldpassword);
        if (!oldPasswordMd5.equals(sysUser.getPassword())) {
            return false;
        }
        // 更新新密码
        String newPasswordMd5 = MD5Utils.encrypt(newpassword);
        userDao.changePassword(uid, newPasswordMd5);
        return true;
    }
}
