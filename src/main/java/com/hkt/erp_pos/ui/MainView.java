package com.hkt.erp_pos.ui;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.hkt.erp_pos.common.SceneManager;
import com.hkt.erp_pos.common.View;
import com.hkt.erp_pos.model.User;
import com.hkt.erp_pos.security.CurrentUserService;
import com.hkt.erp_pos.ui.menu.MenuBuilder;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

@Component
@Scope("prototype")
public class MainView implements View {

    @Autowired
    private CurrentUserService currentUserService;

    @Autowired
    private MenuBuilder menuBuilder;

    @Autowired
    private SceneManager sceneManager;

    @Override
    public void show(Stage stage) {

        User user = currentUserService.getCurrentUser();

        BorderPane root = new BorderPane();

        // ================= SIDEBAR =================
        VBox sidebar = menuBuilder.build(user);
        sidebar.getStyleClass().add("sidebar");

        // ================= DEFAULT CONTENT =================
        Label defaultContent = new Label("Welcome ERP POS");
        defaultContent.getStyleClass().add("content");

        root.setLeft(sidebar);
        root.setCenter(defaultContent);

        // ================= SCENE =================
        Scene scene = new Scene(root, 1000, 600);

        scene.getStylesheets().add(
                getClass().getResource("/styles/MainView.css").toExternalForm()
        );

        stage.setScene(scene);
        stage.setTitle("ERP POS");
        stage.show();
    }
}