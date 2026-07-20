package com.hkt.erp_pos.ui.user;

import javafx.geometry.Insets;
import javafx.scene.control.Label;


import com.hkt.erp_pos.model.User;

import javafx.scene.layout.GridPane;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class UserDetailPane extends GridPane {
	
	   private final Label idValue = new Label("-");
	private final  Label usernameValue = new Label("-");
	private final Label roleValue = new Label("-");
	private final Button btnEdit = new Button("Edit");
	private final Button btnDelete = new Button("Delete");
	private final Button btnResetPassword = new Button("Reset Password");
	
	public UserDetailPane () {
		iniUI();
	    btnDelete.setOnAction(e -> {
	        System.out.println("DELETE IN DETAIL");
	    });

	    btnEdit.setOnAction(e -> {
	        System.out.println("EDIT IN DETAIL");
	    });
	}
	private void iniUI () {
		  HBox actionBox = new HBox(10 , btnEdit , btnDelete ,btnResetPassword );
		    add(actionBox , 0 ,3,2,1 );
		    
		    
	    setPadding(new Insets(15));
	    setHgap(10);
	    setVgap(10);

	    add(new Label("ID:"), 0, 0);
	    add(idValue, 1, 0);

	    add(new Label("Username:"), 0, 1);
	    add(usernameValue, 1, 1);

	    add(new Label("Role:"), 0, 2);
	    add(roleValue, 1, 2);
	    
	  
	}
	public void setUser(User user ) {
		
		idValue.setText(String.valueOf(user.getId()));
		usernameValue.setText(user.getUsername());
		roleValue.setText(user.getRole().name());
	}
	public void clear () {
		
	    idValue.setText("-");
	    usernameValue.setText("-");
	    roleValue.setText("-");
	
	}
	public Button getBtnEdit() {
	    return btnEdit;
	}

	public Button getBtnDelete() {
	    return btnDelete;
	}
	public Button getBtnResetPassword() {
	    return btnResetPassword;
	}
}
