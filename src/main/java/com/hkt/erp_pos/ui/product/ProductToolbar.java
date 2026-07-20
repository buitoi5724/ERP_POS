package com.hkt.erp_pos.ui.product;

import com.hkt.erp_pos.enums.ProductStatus;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

public class ProductToolbar extends HBox {

    private final TextField txtSearch = new TextField();

    private final ComboBox<String> cbBrand = new ComboBox<>();

    private final ComboBox<String> cbCategory = new ComboBox<>();

    private final ComboBox<ProductStatus> cbStatus = new ComboBox<>();

    private final Button btnAdd = new Button("+ Add Product");

    public ProductToolbar() {

        initialize();
    }

    private void initialize() {

        getStyleClass().add("product-toolbar");

        setSpacing(10);
        setPadding(new Insets(15));
        setAlignment(Pos.CENTER_LEFT);

        txtSearch.setPromptText("Search product...");
        txtSearch.setPrefWidth(250);

        cbBrand.setPromptText("Brand");
        cbBrand.setPrefWidth(150);

        cbCategory.setPromptText("Category");
        cbCategory.setPrefWidth(150);

        cbStatus.setPromptText("Status");
        cbStatus.setPrefWidth(150);

        HBox spacer = new HBox();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        btnAdd.getStyleClass().add("product-add-btn");

        getChildren().addAll(
                txtSearch,
                cbBrand,
                cbCategory,
                cbStatus,
                spacer,
                btnAdd
        );
    }

    // ================= Getter =================

    public TextField getTxtSearch() {
        return txtSearch;
    }

    public ComboBox<String> getCbBrand() {
        return cbBrand;
    }

    public ComboBox<String> getCbCategory() {
        return cbCategory;
    }

    public ComboBox<ProductStatus> getCbStatus() {
        return cbStatus;
    }

    public Button getBtnAdd() {
        return btnAdd;
    }
    public void loadBrands(java.util.List<String> brands) {

        cbBrand.getItems().clear();
        cbBrand.getItems().add("All");
        cbBrand.getItems().addAll(brands);
        cbBrand.getSelectionModel().selectFirst();
    }

    public void loadCategories(java.util.List<String> categories) {

        cbCategory.getItems().clear();
        cbCategory.getItems().add("All");
        cbCategory.getItems().addAll(categories);
        cbCategory.getSelectionModel().selectFirst();
    }

    public void loadStatus() {

        cbStatus.getItems().clear();

        cbStatus.getItems().add(null);   // All

        cbStatus.getItems().addAll(ProductStatus.values());

        cbStatus.setButtonCell(new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(ProductStatus item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setText(null);
                } else if (item == null) {
                    setText("All");
                } else {
                    setText(item.name());
                }
            }
        });

        cbStatus.setCellFactory(list -> new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(ProductStatus item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setText(null);
                } else if (item == null) {
                    setText("All");
                } else {
                    setText(item.name());
                }
            }
        });
        txtSearch.getStyleClass().add("product-search");

        cbBrand.getStyleClass().add("product-combo");
        cbCategory.getStyleClass().add("product-combo");
        cbStatus.getStyleClass().add("product-combo");

        btnAdd.getStyleClass().add("product-add-btn");
        cbStatus.getSelectionModel().selectFirst();
    }
}