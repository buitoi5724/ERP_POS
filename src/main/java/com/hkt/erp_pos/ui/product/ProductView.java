package com.hkt.erp_pos.ui.product;

import com.hkt.erp_pos.common.SceneManager;
import com.hkt.erp_pos.common.View;
import com.hkt.erp_pos.model.Product;
import com.hkt.erp_pos.service.ProductService;
import com.hkt.erp_pos.ui.MainView;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Scope("prototype")
public class ProductView implements View {

	private final ProductService productService;
	private final SceneManager sceneManager;

	private final BorderPane root = new BorderPane();

	private final ProductToolbar toolbar = new ProductToolbar();
	private final ProductTable table = new ProductTable();
	private final ProductDetailPane detailPane = new ProductDetailPane();
	private final HBox topBar = new HBox();
	private final Button backBtn = new Button("← Back");
	
	public ProductView(ProductService productService, SceneManager sceneManager) {

		this.productService = productService;
		this.sceneManager = sceneManager;

		initUI();

		loadData();

		loadFilters();

		bindEvents();
	}

	// ================= UI =================

	// ================= UI =================

	private void initUI() {
		initStyle();
		initLayout();
	}

	private void initStyle() {
		root.getStyleClass().add("product-root");
		topBar.getStyleClass().add("product-topbar");
		toolbar.getStyleClass().add("product-toolbar");
		table.getStyleClass().add("product-table");
		detailPane.getStyleClass().add("product-detail");

		backBtn.getStyleClass().add("product-back-btn");
	}

	private void initLayout() {
		root.setPadding(new Insets(10));
		topBar.setSpacing(10);
		topBar.setPadding(new Insets(10));
		topBar.getChildren().addAll(backBtn, toolbar);
		root.setTop(topBar);
		root.setCenter(table);
		root.setRight(detailPane);
	}

	// ================= DATA =================
	private void loadData() {

		List<Product> products = productService.findAll();

		table.setData(products);

		updateSelection(products);
	}

	private void updateSelection(List<Product> products) {

		if (products.isEmpty()) {
			detailPane.clear();
			return;
		}
		table.getTable().getSelectionModel().selectFirst();

		detailPane.setProduct(products.get(0));
	}

	private void refresh() {

		loadData();

		loadFilters();
	}

	private void refreshTable() {

		table.setData(productService.filter(toolbar.getTxtSearch().getText(), toolbar.getCbBrand().getValue(),
				toolbar.getCbCategory().getValue(), toolbar.getCbStatus().getValue()));
	}

	private void loadFilters() {
		List<Product> products = productService.findAll();
		List<String> brands = products.stream().map(Product::getBrand).filter(b -> b != null && !b.isBlank()).distinct()
				.sorted().toList();
		List<String> categories = products.stream().map(Product::getCategory).filter(c -> c != null && !c.isBlank())
				.distinct().sorted().toList();
		toolbar.loadBrands(brands);

		toolbar.loadCategories(categories);

		toolbar.loadStatus();
	}
	// ================= EVENTS =================

	private void bindEvents() {

		bindBack();

		bindTableSelection();

		bindSearch();

		bindFilters();

		bindAdd();

		bindEdit();

		bindDelete();

	}

	private void bindBack() {

		backBtn.setOnAction(e -> sceneManager.switchScene(MainView.class));

	}

	private void bindSearch() {

		toolbar.getTxtSearch().textProperty().addListener((obs, oldValue, newValue) -> refreshTable());

	}

	private void bindTableSelection() {

		table.getTable().getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {

			if (newValue != null) {
				detailPane.setProduct(newValue);
			} else {
				detailPane.clear();
			}

		});

	}

	private void bindFilters() {

		toolbar.getCbBrand().setOnAction(e -> refreshTable());

		toolbar.getCbCategory().setOnAction(e -> refreshTable());

		toolbar.getCbStatus().setOnAction(e -> refreshTable());

	}

	private void bindAdd() {

		toolbar.getBtnAdd().setOnAction(e -> addProduct());

	}

	private void addProduct() {

		ProductFormDialog dialog = new ProductFormDialog();

		dialog.setProduct(null);

		dialog.showAndWait();

		if (!dialog.isSaved()) {
			return;
		}

		productService.addProduct(dialog.getProduct());

		refresh();

		selectLastRow();

		showInfo("Product added successfully.");
	}

	private void bindEdit() {

		detailPane.getBtnEdit().setOnAction(e -> editProduct());
	}

	private void editProduct() {
		Product selected = table.getSelectedProduct();

		if (selected == null) {
			return;
		}

		ProductFormDialog dialog = new ProductFormDialog();

		dialog.setProduct(selected);

		dialog.showAndWait();

		if (!dialog.isSaved()) {
			return;
		}

		productService.updateProduct(dialog.getProduct());

		refresh();

		reselectById(selected.getId());

		showInfo("Product updated successfully.");
	}

	private void bindDelete() {
		detailPane.getBtnDelete().setOnAction(e -> deleteProduct());
	}

	private void deleteProduct() {

		Product selected = table.getSelectedProduct();

		if (selected == null) {
			return;
		}

		Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

		alert.setTitle("Delete Product");

		alert.setHeaderText("Delete \"" + selected.getName() + "\" ?");

		alert.setContentText("This action cannot be undone.");

		if (alert.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
			return;
		}

		productService.deleteProduct(selected.getId());

		refresh();

		detailPane.clear();

		showInfo("Product deleted successfully.");
	}

	// ================= HELPERS =================

	private void selectLastRow() {

		var items = table.getTable().getItems();

		if (!items.isEmpty()) {

			table.getTable().getSelectionModel().select(items.size() - 1);

		}

	}

	private void reselectById(Long id) {

		for (Product p : table.getTable().getItems()) {

			if (p.getId().equals(id)) {

				table.getTable().getSelectionModel().select(p);

				detailPane.setProduct(p);

				break;
			}

		}

	}

	private void showInfo(String message) {

		Alert alert = new Alert(Alert.AlertType.INFORMATION);

		alert.setTitle("Success");

		alert.setHeaderText(null);

		alert.setContentText(message);

		alert.showAndWait();

	}
	// ================= VIEW =================

	@Override
	public void show(Stage stage) {

		Scene scene = new Scene(root, 1200, 700);

		scene.getStylesheets().add(getClass().getResource("/styles/product/ProductView.css").toExternalForm());

		scene.getStylesheets().add(getClass().getResource("/styles/product/ProductToolbar.css").toExternalForm());

		scene.getStylesheets().add(getClass().getResource("/styles/product/ProductTable.css").toExternalForm());

		scene.getStylesheets().add(getClass().getResource("/styles/product/ProductDetailPane.css").toExternalForm());

		stage.setScene(scene);
		stage.setTitle("Products");
		stage.show();
	}

}