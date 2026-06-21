package com.hkt.erp_pos;

import com.hkt.erp_pos.ui.login.LoginView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication extends Application {
	@Override
	public void start(Stage stage) {
		stage.setWidth(600);
		stage.setHeight(400);
		stage.setResizable(true);
		stage.centerOnScreen();
	    LoginView loginView =
	            new LoginView();

	    loginView.show(stage);
	}

	public static void main(String[] args) {
		launch(args);
	}
}