package com.hkt.erp_pos.ui.dashboard;

import com.hkt.erp_pos.common.Session;
import com.hkt.erp_pos.enums.Role;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardView {

    public Scene getScene(Stage stage) {

        Label title =
                new Label("Dashboard ERP POS");

        Label userInfo =
                new Label(
                        "Xin chào: "
                        + Session.getCurrentUser()
                                .getUsername()
                );

        Button btnProduct =
                new Button("Product");

        Button btnCategory =
                new Button("Category");

        Button btnCustomer =
                new Button("Customer");

        Button btnReport =
                new Button("Report");

        // PHÂN QUYỀN
        if (Session.getCurrentUser()
                .getRole() == Role.STAFF) {

            btnReport.setVisible(false);
        }

        VBox root =
                new VBox(
                        15,
                        title,
                        userInfo,
                        btnProduct,
                        btnCategory,
                        btnCustomer,
                        btnReport
                );

        root.setAlignment(
                Pos.CENTER
        );

        return new Scene( root );
    }
}