package com.hkt.erp_pos.ui.product;

import com.hkt.erp_pos.model.Product;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

public class ProductTable extends VBox {

    private final TableView<Product> table = new TableView<>();

    private final ObservableList<Product> data = FXCollections.observableArrayList();

    public ProductTable() {

        getStyleClass().add("product-table-pane");

        initialize();
    }
    private void initialize() {
    	table.getStyleClass().add("product-table");
        TableColumn<Product, String> colSku = new TableColumn<>("SKU");
        colSku.setCellValueFactory(new PropertyValueFactory<>("sku"));

        TableColumn<Product, String> colName = new TableColumn<>("Name");
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Product, String> colBrand = new TableColumn<>("Brand");
        colBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));

        TableColumn<Product, String> colCategory = new TableColumn<>("Category");
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));

        TableColumn<Product, Double> colPrice = new TableColumn<>("Price");
        colPrice.setCellValueFactory(new PropertyValueFactory<>("sellingPrice"));

        TableColumn<Product, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(
                colSku,
                colName,
                colBrand,
                colCategory,
                colPrice,
                colStatus
        );

        table.setItems(data);

        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        table.getStyleClass().add("product-table");

        getChildren().add(table);
    }

    // ================= API cho ProductView =================

    public void setData(java.util.List<Product> products) {
        data.setAll(products);
    }

    public Product getSelectedProduct() {
        return table.getSelectionModel().getSelectedItem();
    }

    public TableView<Product> getTable() {
        return table;
    }

    public void clearSelection() {
        table.getSelectionModel().clearSelection();
    }
}