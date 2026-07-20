package com.hkt.erp_pos.security;

import com.hkt.erp_pos.model.User;
import org.springframework.stereotype.Service;

@Service
public class PermissionService {

    public boolean hasPermission(User user, String permission) {

        if (user == null) return false;

        // ADMIN full quyền
        if ("ADMIN".equals(user.getRole().name())) {
            return true;
        }

        // logic mở rộng sau này (DB/role-permission table)
        return switch (permission) {
            case "PRODUCT_VIEW" -> true;
            case "SALE_VIEW" -> true;
            default -> false;
        };
    }
}