package com.hkt.erp_pos.enums;

import java.util.Set;

public enum Role {

    ADMIN(
        Set.of(
            Permission.PRODUCT_VIEW,
            Permission.PRODUCT_CREATE,
            Permission.PRODUCT_EDIT,
            Permission.PRODUCT_DELETE,
            Permission.USER_VIEW,
            Permission.USER_CREATE,
            Permission.USER_EDIT,
            Permission.USER_DELETE,
            Permission.REPORT_VIEW
        )
    ),

    STAFF(
        Set.of(
            Permission.PRODUCT_VIEW,
            Permission.PRODUCT_CREATE
        )
    );

    private final Set<Permission> permissions;

    Role(Set<Permission> permissions) {
        this.permissions = permissions;
    }

    public Set<Permission> getPermissions() {
        return permissions;
    }

    public boolean has(Permission p) {
        return permissions.contains(p);
    }
}