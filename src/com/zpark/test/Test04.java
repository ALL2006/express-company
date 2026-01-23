package com.zpark.test;

import com.zpark.pojo.SysUser;
import com.zpark.service.UserService;
import com.zpark.service.UserServicelmpl;

import java.sql.SQLException;

public class Test04 {
    public static void main(String[] args) throws SQLException {

        UserService userService = new UserServicelmpl();
        SysUser sysUser = userService.login("root123", "123456");
        System.out.println(sysUser);

    }
}
