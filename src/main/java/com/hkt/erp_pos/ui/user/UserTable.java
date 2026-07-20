package com.hkt.erp_pos.ui.user;

import java.util.List;

import com.hkt.erp_pos.enums.Role;
import com.hkt.erp_pos.model.User;

import javafx.collections.FXCollections;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class UserTable {

    private final TableView<User> table = new TableView<>();

    private final TableColumn<User, Integer> idColumn =
            new TableColumn<>("ID");

    private final TableColumn<User, String> usernameColumn =
            new TableColumn<>("Username");

    private final TableColumn<User, Role> roleColumn =
            new TableColumn<>("Role");

    public UserTable() {
        initTable();
    }

    private void initTable() {

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));

        table.getColumns().addAll(
                idColumn,
                usernameColumn,
                roleColumn
        );

        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        table.setPlaceholder(new Label("Không có dữ liệu"));
    }

    public void setData(List<User> users) {
        table.setItems(FXCollections.observableArrayList(users));
    }

    public User getSelectedUser() {
        return table.getSelectionModel().getSelectedItem();
    }

    public TableView<User> getTable() {
        return table;
    }
}