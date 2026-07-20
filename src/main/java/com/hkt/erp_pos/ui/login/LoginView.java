package com.hkt.erp_pos.ui.login;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

import com.hkt.erp_pos.common.SceneManager;
import com.hkt.erp_pos.common.Session;
import com.hkt.erp_pos.common.View;
import com.hkt.erp_pos.enums.Role;
import com.hkt.erp_pos.model.User;
import com.hkt.erp_pos.security.CustomUserDetails;
import com.hkt.erp_pos.service.AuthService;
import com.hkt.erp_pos.ui.MainView;
//import com.hkt.erp_pos.ui.dashboard.DashboardView;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

@Component
public class LoginView implements View {

    @Autowired
    private AuthService authService;

    @Autowired
    private SceneManager sceneManager;

    @Override
    public void show(Stage stage) {

        Label companyLabel = new Label("HKT ERP POS");
        companyLabel.getStyleClass().add("company-title");

        Label loginLabel = new Label("ĐĂNG NHẬP HỆ THỐNG");
        loginLabel.getStyleClass().add("login-title");

        Label usernameLabel = new Label("Tài khoản:");
        Label passwordLabel = new Label("Mật khẩu:");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Nhập tài khoản");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Nhập mật khẩu");

        Label messageLabel = new Label();
        messageLabel.getStyleClass().add("error-label");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(15);
        form.setAlignment(Pos.CENTER);

        form.add(usernameLabel, 0, 0);
        form.add(usernameField, 1, 0);

        form.add(passwordLabel, 0, 1);
        form.add(passwordField, 1, 1);

        Button loginButton = new Button("Đăng nhập");
        Button registerButton = new Button("Đăng ký");
        Button forgotPasswordButton = new Button("Quên mật khẩu?");

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(loginButton, registerButton, forgotPasswordButton);

        loginButton.setOnAction(e -> {

            User user = login(usernameField, passwordField);

            if (user == null) {
                messageLabel.setText("Sai tài khoản hoặc mật khẩu");
                return;
            }
            Session.setCurrentUser(user);
            System.out.println("Current Login User: " + Session.getCurrentUser().getUsername());
            if (user.getRole() == Role.ADMIN) {
                System.out.println("Đăng nhập ADMIN");
            } else if (user.getRole() == Role.STAFF) {
                System.out.println("Đăng nhập STAFF");
            }

            sceneManager.switchScene(MainView.class);
        });

        registerButton.setOnAction(e -> {
            sceneManager.switchScene(RegisterView.class);
        });

        forgotPasswordButton.setOnAction(e -> {
            sceneManager.switchScene(ForgotPasswordView.class);
        });

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        root.getChildren().addAll(
                companyLabel,
                loginLabel,
                form,
                buttonBox,
                messageLabel);

        Scene scene = new Scene(root);

        scene.getStylesheets().add(
                getClass()
                        .getResource("/styles/LoginView.css")
                        .toExternalForm());

        stage.setTitle("ERP POS Login");
        stage.setScene(scene);
        stage.show();
    }

    private User login(TextField txtUsername, TextField txtPassword) {

        try {

            User user = authService.login(
                    txtUsername.getText(),
                    txtPassword.getText()
            );

            return user;

        } catch (AuthenticationException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText("Sai tài khoản hoặc mật khẩu");
            alert.show();

            return null;
        }
    }
}