package com.hkt.erp_pos.common;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection conn =
                new DatabaseConnection()
                .getConnection();

        if (conn != null) {

            System.out.println(
                    "Kết nối thành công"
            );

        } else {

            System.out.println(
                    "Kết nối thất bại"
            );
        }
    }
}