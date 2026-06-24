package com.hkt.erp_pos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import com.hkt.erp_pos.common.SceneManager;
import com.hkt.erp_pos.ui.login.LoginView;

import javafx.application.Application;
import javafx.stage.Stage;

@SpringBootApplication
public class MainApplication extends Application {

    private ConfigurableApplicationContext context;

    @Override
    public void init() {
        context = new SpringApplicationBuilder(MainApplication.class).run();
    }

    @Override
    public void start(Stage stage) {

        stage.setWidth(600);
        stage.setHeight(400);
        stage.setResizable(true);
        stage.centerOnScreen();

        SceneManager sceneManager = context.getBean(SceneManager.class);

        // ⭐ QUAN TRỌNG NHẤT
        sceneManager.setStage(stage);

        // bắt đầu app
        sceneManager.switchScene(LoginView.class);
    }

    @Override
    public void stop() {
        context.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}