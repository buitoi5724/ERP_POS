package com.hkt.erp_pos.ui.user;
import com.hkt.erp_pos.enums.Role;
import com.hkt.erp_pos.model.User;
import javafx.geometry.Insets;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;


public class UserFormDialog {

	private final Dialog<ButtonType> dialog = new Dialog<>();
	private final TextField txtUsername = new TextField();
	private final PasswordField txtPassword = new PasswordField();
	private final ComboBox<Role> cbRole = new ComboBox<Role>();
	 private User user ;
	 private boolean saved = false ;
	 
	 

	 public UserFormDialog() {
		 initUI();
		bindEvents();
		
		 
	 }
	 private void initUI() {
		    dialog.setTitle("User");

		    dialog.getDialogPane().getButtonTypes().addAll(
		            ButtonType.OK,
		            ButtonType.CANCEL
		    );

		    GridPane grid = new GridPane();

		    grid.setHgap(10);
		    grid.setVgap(10);
		    grid.setPadding(new Insets(15));
		    
		    grid.add(new Label("Username"), 0, 0);
		    grid.add(txtUsername, 1, 0);

		    grid.add(new Label("Password"), 0, 1);
		    grid.add(txtPassword, 1, 1);

		    grid.add(new Label("Role"), 0, 2);
		    grid.add(cbRole, 1, 2);
		    
		    cbRole.getItems().addAll(Role.values());
		    dialog.getDialogPane().setContent(grid);
	 
	 }

	 private void bindEvents() {

			    dialog.setResultConverter(button -> {

			        if (button == ButtonType.OK) {

			            user.setUsername(txtUsername.getText().trim());
			            user.setPassword(txtPassword.getText());
			            user.setRole(cbRole.getValue());

			            saved = true;
			        }

			        return button;
			    });
			}
	 

	 public void setUser(User user) {
		
			    if (user == null) {

			        this.user = new User();

			        txtUsername.clear();
			        txtPassword.clear();
			        cbRole.getSelectionModel().clearSelection();

			        return;
			    }

			    this.user = user;

			    txtUsername.setText(user.getUsername());
			    txtPassword.setText(user.getPassword());  
			    cbRole.setValue(user.getRole());
			}
	 

	 public User getUser() {
	     return user;
	 }

	 public boolean isSaved() {
	     return saved;
	 }

	 public void showAndWait() {
	     dialog.showAndWait();
	 }
}

