package com.hkt.erp_pos.ui.menu;

import javafx.scene.control.Button;

public class MenuItem {

    private String title;
    private String permission;
    private Runnable action;
    private Button button;

    public MenuItem(String title, String permission, Runnable action) {
        this.title = title;
        this.permission = permission;
        this.action = action;
        this.button = new Button(title);

        this.button.setOnAction(e -> action.run());
    }

    public Button getButton() {
        return button;
    }

    public String getPermission() {
        return permission;
    }
}