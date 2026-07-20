package com.hkt.erp_pos.security;

import com.hkt.erp_pos.common.AppSession;
import com.hkt.erp_pos.enums.Permission;
import com.hkt.erp_pos.model.User;

public class PermissionChecker {

    public static boolean can(Permission permission) {

        User user = AppSession.getUser();

        if (user == null) return false;

        return user.getRole().has(permission);
    }
}