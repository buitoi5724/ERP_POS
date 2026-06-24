package com.hkt.erp_pos.common;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() {

        try {

            System.out.println("Bắt đầu kết nối DB");

            String url =
                    "jdbc:sqlserver://localhost:1433;databaseName=erp_pos;encrypt=true;trustServerCertificate=true";

            Connection conn = DriverManager.getConnection(
                    url,
                    "sa",
                    "123456"
            );

            System.out.println("Kết nối DB thành công");

            return conn;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}