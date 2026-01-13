package com.dymcode.Druid;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static DataSource dataSource;

    //创建线程池
    static {
        try{
            Properties properties = new Properties();
            properties.load( DatabaseConnection.class.getClassLoader().getResourceAsStream("druid.properties"));
            dataSource = DruidDataSourceFactory.createDataSource(properties);
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("数据库连接失败",e);
        }
    }


    //创建连接
    public static  Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }


}
