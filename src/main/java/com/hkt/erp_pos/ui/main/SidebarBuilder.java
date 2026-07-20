package com.hkt.erp_pos.ui.main;

import com.hkt.erp_pos.enums.Permission;
import com.hkt.erp_pos.security.PermissionChecker;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class SidebarBuilder {

    public static void build(VBox sidebar) {

        sidebar.getChildren().clear();

        if (PermissionChecker.can(Permission.PRODUCT_VIEW)) {
            sidebar.getChildren().add(new Button("Product"));
        }

        if (PermissionChecker.can(Permission.USER_VIEW)) {
            sidebar.getChildren().add(new Button("Users"));
        }

        if (PermissionChecker.can(Permission.REPORT_VIEW)) {
            sidebar.getChildren().add(new Button("Reports"));
        }
    }
}