//package com.hkt.erp_pos.ui.dashboard;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//import com.hkt.erp_pos.common.View;
//import com.hkt.erp_pos.enums.Role;
//import com.hkt.erp_pos.model.User;
//import com.hkt.erp_pos.security.CurrentUserService;
//
//import javafx.geometry.Pos;
//import javafx.scene.Scene;
//import javafx.scene.control.Button;
//import javafx.scene.control.Label;
//import javafx.scene.layout.VBox;
//import javafx.stage.Stage;
//
//@Component
//public class DashboardView implements View {
//
//    @Autowired
//    private CurrentUserService currentUserService;
//
//    @Override
//    public void show(Stage stage) {
//
//        User currentUser = currentUserService.getCurrentUser();
//
//        Label title = new Label("Dashboard ERP POS");
//
//        Label userInfo = new Label(
//                "Xin chào: " + currentUser.getUsername());
//
//        Button btnProduct = new Button("Product");
//
//        Button btnCategory = new Button("Category");
//
//        Button btnCustomer = new Button("Customer");
//
//        Button btnReport = new Button("Report");
//
//        // Phân quyền
//        if (currentUser.getRole() == Role.STAFF) {
//
//            btnReport.setVisible(false);
//        }
//
//        VBox root = new VBox(
//                15,
//                title,
//                userInfo,
//                btnProduct,
//                btnCategory,
//                btnCustomer,
//                btnReport);
//
//        root.setAlignment(Pos.CENTER);
//
//        Scene scene = new Scene(root);
//
//        stage.setScene(scene);
//        stage.show();
//    }
//}