package com.hkt.erp_pos.ui.login;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import com.hkt.erp_pos.model.User;
import com.hkt.erp_pos.common.SceneManager;
import com.hkt.erp_pos.common.View;
import com.hkt.erp_pos.enums.Role;
import com.hkt.erp_pos.service.AuthService;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.hkt.erp_pos.common.SceneManager;
import com.hkt.erp_pos.ui.login.LoginView;
@Component
public class RegisterView implements View {
	
	@Autowired
	private AuthService authService;
	
	@Autowired
	private SceneManager sceneManager;
	
	@Override
	public void show(Stage stage) {

		// Company
		Label companyLabel = new Label("HKT ERP POS");

		companyLabel.getStyleClass().add("company-title");

		Label subTitleLabel = new Label("Enterprise Management System");

		subTitleLabel.getStyleClass().add("sub-title");

		// Title
		Label titleLabel = new Label("ĐĂNG KÝ TÀI KHOẢN");

		titleLabel.getStyleClass().add("form-title");

		// Labels
		Label usernameLabel = new Label("Tên đăng nhập:");

		Label passwordLabel = new Label("Mật khẩu:");

		Label confirmPasswordLabel = new Label("Xác nhận mật khẩu:");

		Label roleLabel = new Label("Vai trò:");

		// Fields
		TextField usernameField = new TextField();

		usernameField.setPromptText("Nhập tên đăng nhập");

		PasswordField passwordField = new PasswordField();

		passwordField.setPromptText("Nhập mật khẩu");

		PasswordField confirmPasswordField = new PasswordField();

		confirmPasswordField.setPromptText("Nhập lại mật khẩu");

		// ERP thực tế thường chỉ cho đăng ký STAFF
		Label roleValueLabel = new Label("STAFF");

		// Message
		Label messageLabel = new Label();

		messageLabel.getStyleClass().add("message-label");

		// Form
		GridPane form = new GridPane();

		form.setHgap(15);
		form.setVgap(15);
		form.setAlignment(Pos.CENTER);

		form.add(usernameLabel, 0, 0);
		form.add(usernameField, 1, 0);

		form.add(passwordLabel, 0, 1);
		form.add(passwordField, 1, 1);

		form.add(confirmPasswordLabel, 0, 2);
		form.add(confirmPasswordField, 1, 2);

		form.add(roleLabel, 0, 3);
		form.add(roleValueLabel, 1, 3);

		// Buttons
		Button registerButton = new Button("Đăng ký");

		Button resetButton = new Button("Làm mới");

		Button backButton = new Button("Quay lại");

		HBox buttonBox = new HBox(10);

		buttonBox.setAlignment(Pos.CENTER);

		buttonBox.getChildren().addAll(registerButton, resetButton, backButton);

		// Card
		VBox card = new VBox(10);

		card.setAlignment(Pos.CENTER);

		card.setPadding(new Insets(30));

		card.setMaxWidth(350);

		card.getStyleClass().add("card");

		card.getChildren().addAll(titleLabel, form, buttonBox, messageLabel);

		// Root
		VBox root = new VBox(20);

		root.setAlignment(Pos.CENTER);

		root.setPadding(new Insets(30));

		root.getChildren().addAll(companyLabel, subTitleLabel, card);

		// Register
		registerButton.setOnAction(e -> {

			String username = usernameField.getText().trim();

			String password = passwordField.getText();

			String confirmPassword = confirmPasswordField.getText();

			if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {

				messageLabel.setStyle("-fx-text-fill:red;");

				messageLabel.setText("Vui lòng nhập đầy đủ thông tin");

				return;
			}

			if (!password.equals(confirmPassword)) {
				messageLabel.setText("Mật khẩu xác nhận không khớp");
				return;
			}

			boolean result = authService.register(username, password, Role.STAFF);
			if (!result) {

			    messageLabel.setStyle("-fx-text-fill:red;");
			    messageLabel.setText("Tài khoản đã tồn tại");

			    return;
			}

			Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setHeaderText(null);
			alert.setContentText("Đăng ký thành công");
			alert.showAndWait();

			sceneManager.switchScene(LoginView.class);
		});

		// Reset
		resetButton.setOnAction(e -> {

			usernameField.clear();
			passwordField.clear();
			confirmPasswordField.clear();

			messageLabel.setText("");
		});

		// Back
		backButton.setOnAction(e -> {
		    sceneManager.switchScene(LoginView.class);
		});

		Scene scene = new Scene(root);
		
		scene.getStylesheets().add(getClass().getResource("/styles/RegisterView.css").toExternalForm()
		);
		stage.setTitle("HKT ERP POS - Register");
		stage.setScene(scene);

		stage.show();
	}
}