package com.hkt.erp_pos.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import javafx.stage.Stage;
@Component
	public class SceneManager {
	    @Autowired
	    private ApplicationContext context;
	    private Stage stage;
	    public void setStage(Stage stage) {
	        this.stage = stage;
	    }
	    public void switchScene(Class<? extends View> viewClass) {
	        try {
	            View view = context.getBean(viewClass);
	            view.show(stage);
	        } catch (Exception e) {
	            e.printStackTrace(); // ⭐ quan trọng nhất
	        }
	    }
	}