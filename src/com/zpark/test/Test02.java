package com.zpark.test;

import com.zpark.pojo.SysUser;
import com.zpark.utils.DruidUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class Test02 {
    public static void main(String[] args) throws SQLException {

        QueryRunner qr = new QueryRunner(DruidUtils.getDataSource());
        String sql ="SELECT * from sys_user WHERE username=? and password=?";
        SysUser sysUser = qr.query(sql ,
                new BeanHandler<SysUser>(SysUser.class) ,
                "root123",
                "e10adc3949ba59abbe56e057f20f883e" );
        System.out.println(sysUser);
    }
}

