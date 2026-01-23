package com.zpark.test;

import com.zpark.dao.UserDao;
import com.zpark.dao.UserDaolmpl;
import com.zpark.pojo.SysUser;

import java.sql.SQLException;

public class Test03 {
    public static void main(String[] args) throws SQLException {

        UserDao userDao = new UserDaolmpl();
        SysUser sysUser = userDao.login("root123", "e10adc3949ba59abbe56e057f20f883e");
        System.out.println(sysUser);
    }
}
