package com.hkt.erp_pos.ui.user;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.hkt.erp_pos.common.SceneManager;
import com.hkt.erp_pos.common.View;
import com.hkt.erp_pos.enums.Role;
import com.hkt.erp_pos.model.User;
import com.hkt.erp_pos.service.UserService;
import com.hkt.erp_pos.ui.MainView;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import com.hkt.erp_pos.common.Session;
@Component
@Scope("prototype")
public class UserView implements View {

    private final UserService userService;
    private final SceneManager sceneManager;

    private final BorderPane root = new BorderPane();

    private final UserTable table = new UserTable();
    private final UserDetailPane detailPane = new UserDetailPane();

    private final UserToolbar toolbar = new UserToolbar();
    private final Button backBtn = new Button("← Back");

    public UserView(UserService userService,
                    SceneManager sceneManager) {

        this.userService = userService;
        this.sceneManager = sceneManager;

        initUI();
        loadData();
        bindEvents();
    }

    // ================= UI =================

    private void initUI() {

        root.setPadding(new Insets(10));

        toolbar.getChildren().add(0, backBtn);

        root.setTop(toolbar);
        root.setCenter(table.getTable());
        root.setRight(detailPane);
    }

    // ================= DATA =================

    private void loadData() {

        List<User> users = userService.findAll();

        table.setData(users);

        if (!users.isEmpty()) {

            table.getTable().getSelectionModel().selectFirst();

            detailPane.setUser(users.get(0));

        } else {

            detailPane.clear();
        }
    }

    // ================= EVENTS =================

    private void bindEvents() {

    	toolbar.getCbRole().setOnAction(e -> {

    	    String value = toolbar.getCbRole().getValue();

    	    if ("All".equals(value)) {
    	        loadData();
    	    } else {
    	        table.setData(userService.filterByRole(Role.valueOf(value)));
    	    }

    	});
    	toolbar.getBtnRefresh().setOnAction(e -> {

    	    toolbar.getTxtSearch().clear();

    	    loadData();

    	});
    	
        backBtn.setOnAction(e ->
                sceneManager.switchScene(MainView.class)
        );

        table.getTable()
                .getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldValue, newValue) -> {

                    if (newValue != null) {

                        detailPane.setUser(newValue);

                    } else {

                        detailPane.clear();
                    }

                });
        
        detailPane.getBtnEdit().setOnAction(e -> {
        	User selected = table.getSelectedUser();
        	if (selected == null ) {
        		return ;
        	}
        	UserFormDialog dialog = new UserFormDialog();

            dialog.setUser(selected);

            dialog.showAndWait();

            if (dialog.isSaved()) {

                userService.updateUser(dialog.getUser());

                loadData();
            }
       
        	
        });
        detailPane.getBtnDelete().setOnAction(e -> {

            User selected = table.getSelectedUser();

            if (selected == null) {
                return;
            }
            System.out.println("Current User: " + Session.getCurrentUser());
            // Không cho xóa chính mình
            if (Session.getCurrentUser() != null
            		
                    && selected.getId() == Session.getCurrentUser().getId()) {
            	System.out.println("Current ID: " + Session.getCurrentUser().getId());
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Delete User");
                alert.setHeaderText(null);
                alert.setContentText("You cannot delete your own account.");
                alert.showAndWait();

                return;
                
                
            }
            System.out.println("Selected ID: " + selected.getId());
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Delete User");
            alert.setHeaderText(null);
            alert.setContentText("Delete \"" + selected.getUsername() + "\" ?");

            if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {

                try {

                    userService.deleteUser(selected.getId());

                    loadData();

                    detailPane.clear();

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        detailPane.getBtnResetPassword().setOnAction(e -> {

            User selected = table.getSelectedUser();

            if (selected == null) {
                return;
            }

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Reset Password");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Reset password của \"" + selected.getUsername() + "\" về 123456?"
            );

            if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {

                userService.resetPassword(selected.getId());

                Alert success = new Alert(Alert.AlertType.INFORMATION);
                success.setTitle("Success");
                success.setHeaderText(null);
                success.setContentText("Password đã được reset về 123456.");
                success.showAndWait();
            }
        });
        
    }
  
    // ================= VIEW =================

    @Override
    public void show(Stage stage) {

        Scene scene = new Scene(root, 1200, 700);

        stage.setScene(scene);
        stage.setTitle("Users");
        stage.show();
    }
}