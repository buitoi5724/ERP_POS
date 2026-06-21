package com.hkt.erp_pos.ui.login;

import com.hkt.erp_pos.common.Session;
import com.hkt.erp_pos.common.View;
import com.hkt.erp_pos.enums.Role;
import com.hkt.erp_pos.model.User;
import com.hkt.erp_pos.service.AuthService;
import com.hkt.erp_pos.ui.dashboard.DashboardView;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView implements View {

	@Override
	public void show(Stage stage) {

		// Logo / Company Name
		Label companyLabel = new Label("HKT ERP POS");

		companyLabel.getStyleClass().add("company-title");

		Label loginLabel = new Label("ĐĂNG NHẬP HỆ THỐNG");

		loginLabel.getStyleClass().add("login-title");

		// Form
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

		// Buttons
		Button loginButton = new Button("Đăng nhập");

		Button registerButton = new Button("Đăng ký");
		
		Button btnForgotPassword = new Button("Quên mật khẩu?");
		
		HBox buttonBox = new HBox(10);

		buttonBox.setAlignment(Pos.CENTER);

		buttonBox.getChildren().addAll(loginButton, registerButton,btnForgotPassword);

		AuthService authService = new AuthService();

		// Login
		loginButton.setOnAction(e -> {

			String username = usernameField.getText();

			String password = passwordField.getText();

			User user = authService.login(username, password);

			if (user == null) {
				messageLabel.setText("Sai tài khoản hoặc mật khẩu");
				return;
			}
			Session.setCurrentUser(user);    
			// Phân quyền
			if (user.getRole() == Role.ADMIN) {

				System.out.println("Đăng nhập ADMIN");

			} else if (user.getRole() == Role.STAFF) {

				System.out.println("Đăng nhập STAFF"); 
			}

			DashboardView dashboardView = new DashboardView();

			stage.setScene(dashboardView.getScene(stage));
		});

		// Register
		registerButton.setOnAction(e -> {

			View registerView = new RegisterView();

			registerView.show(stage);
		});

		
		btnForgotPassword.setOnAction(e -> {
			
			View forgotPasswordView = new  ForgotPasswordView ();
			forgotPasswordView.show(stage); 
		});
		VBox root = new VBox(20);

		root.setAlignment(Pos.CENTER);

		root.setPadding(new Insets(30));

		root.getChildren().addAll(
			    companyLabel,
			    loginLabel,
			    form,
			    buttonBox,
			    messageLabel
			);

		Scene scene = new Scene(root);

		scene.getStylesheets().add(
		    getClass()
		        .getResource("/styles/LoginView.css")
		        .toExternalForm()
		);

		stage.setTitle("ERP POS Login");
		stage.setScene(scene);
		stage.show();
	}


}