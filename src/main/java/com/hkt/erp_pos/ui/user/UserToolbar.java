package com.hkt.erp_pos.ui.user;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class UserToolbar extends HBox {

    private final Button btnAdd = new Button("Add");
    private final Button btnRefresh = new Button("Refresh");

    private final TextField txtSearch = new TextField();

    // Chuẩn bị sẵn cho bước Filter Role
    private final ComboBox<String> cbRole = new ComboBox<>();

    public UserToolbar() {

        setSpacing(10);
        setPadding(new Insets(10));
        setAlignment(Pos.CENTER_LEFT);

        txtSearch.setPromptText("Search username...");
        txtSearch.setPrefWidth(220);

        cbRole.getItems().addAll("All", "ADMIN", "STAFF");
        cbRole.setValue("All");
        cbRole.setPrefWidth(120);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        getChildren().addAll(
                btnAdd,
                btnRefresh,
                spacer,
                txtSearch,
                cbRole);
    }

    public Button getBtnAdd() {
        return btnAdd;
    }

    public Button getBtnRefresh() {
        return btnRefresh;
    }

    public TextField getTxtSearch() {
        return txtSearch;
    }

    public ComboBox<String> getCbRole() {
        return cbRole;
    }
}