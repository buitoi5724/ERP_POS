package com.hkt.erp_pos.util;

public class PasswordUtil {

    public static boolean isStrongPassword(String password) {
        return password != null && password.length() >= 6;
    }

}