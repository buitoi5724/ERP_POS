package com.hkt.erp_pos.ui.login;

import com.hkt.erp_pos.common.SceneManager;
import com.hkt.erp_pos.common.View;
import com.hkt.erp_pos.service.AuthService;
import com.hkt.erp_pos.util.AlertUtil;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class ForgotPasswordView implements View {

    @Autowired
    private AuthService authService;

    @Autowired
    private SceneManager sceneManager;

    @Override
    public void show(Stage stage) {

        System.out.println("OPEN FORGOT PASSWORD VIEW");

        Label title = new Label("QUÊN MẬT KHẨU");
        title.getStyleClass().add("title");

        TextField txtUsername = new TextField();
        txtUsername.setPromptText("Tên đăng nhập");
        txtUsername.setMaxWidth(250);

        PasswordField txtNewPassword = new PasswordField();
        txtNewPassword.setPromptText("Mật khẩu mới");
        txtNewPassword.setMaxWidth(250);

        Button btnReset = new Button("Đặt lại mật khẩu");
        btnReset.getStyleClass().add("primary-button");
        btnReset.setPrefWidth(120);

        Button backButton = new Button("Quay lại");
        backButton.getStyleClass().add("secondary-button");
        backButton.setPrefWidth(120);

        addHoverEffect(btnReset);
        addHoverEffect(backButton);

        // BACK -> LoginView
        backButton.setOnAction(e ->
                sceneManager.switchScene(LoginView.class)
        );
        // RESET PASSWORD
        btnReset.setOnAction(e -> {

            String username = txtUsername.getText().trim();
            String newPassword = txtNewPassword.getText().trim();

            if (username.isEmpty() || newPassword.isEmpty()) {
                AlertUtil.showError("Vui lòng nhập đầy đủ thông tin");
                return;
            }

            boolean success = authService.forgotPassword(username, newPassword);

            if (success) {
                AlertUtil.showInfo("Đổi mật khẩu thành công");

                sceneManager.switchScene(LoginView.class);

            } else {
                AlertUtil.showError("Không tìm thấy tài khoản");
            }
        });

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(btnReset, backButton);

        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(350);

        card.getChildren().addAll(
                title,
                txtUsername,
                txtNewPassword,
                buttonBox
        );

        VBox root = new VBox(card);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root);

        scene.getStylesheets().add(
                getClass()
                        .getResource("/styles/ForgotPasswordView.css")
                        .toExternalForm()
        );

        stage.setTitle("Quên mật khẩu");
        stage.setMinWidth(500);
        stage.setMinHeight(350);
        stage.setScene(scene);
        stage.show();
    }

    private void addHoverEffect(Button button) {
        button.setOnMouseEntered(e -> {
            button.setScaleX(1.05);
            button.setScaleY(1.05);
        });

        button.setOnMouseExited(e -> {
            button.setScaleX(1.0);
            button.setScaleY(1.0);
        });
    }
}