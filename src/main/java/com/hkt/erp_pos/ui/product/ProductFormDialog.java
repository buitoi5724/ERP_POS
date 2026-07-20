package com.hkt.erp_pos.ui.product;

import com.hkt.erp_pos.enums.ProductStatus;
import com.hkt.erp_pos.model.Product;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;
import java.math.BigDecimal;
import java.io.File;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
public class ProductFormDialog extends Stage {

	
	private final ImageView imageView = new ImageView();

	private final Button btnChooseImage = new Button("Choose Image");

	private String imageUrl;
	
	
    private Product product;
    private boolean saved = false;

    // ========== FIELDS ==========
    private final TextField txtName = new TextField();
    private final TextField txtSku = new TextField();
    private final TextField txtBarcode = new TextField();
    private final TextField txtBrand = new TextField();
    private final TextField txtCategory = new TextField();
    private final TextField txtPrice = new TextField();
    private final ComboBox<ProductStatus> cbStatus = new ComboBox<>();
    private final TextArea txtDescription = new TextArea();

    public ProductFormDialog() {
        initUI();
    }

    private void initUI() {

        setTitle("Product Management");
        initModality(Modality.APPLICATION_MODAL);

        // ================= PROMPT TEXT =================
        txtName.setPromptText("Product name (e.g. iPhone 15 Pro)");
        txtSku.setPromptText("SKU code (e.g. IP15-PRO-128)");
        txtBarcode.setPromptText("Barcode / scan code");
        txtBrand.setPromptText("Brand (Apple, Samsung...)");
        txtCategory.setPromptText("Category (Phone, Laptop...)");
        txtPrice.setPromptText("0.00");
        txtDescription.setPromptText("Product description...");

        cbStatus.getItems().setAll(ProductStatus.values());
        cbStatus.setValue(ProductStatus.ACTIVE);

        txtDescription.setPrefRowCount(3);

        // ================= STYLE WIDTH =================
        setFieldWidth(280);

        // ================= LAYOUT SECTIONS =================
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));

        Label title = new Label("PRODUCT INFORMATION");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(10);

        int row = 0;

        // ===== BASIC INFO =====
        form.add(section("Basic Info"), 0, row, 2, 1); row++;

        form.add(new Label("Name *"), 0, row);
        form.add(txtName, 1, row++);

        form.add(new Label("SKU *"), 0, row);
        form.add(txtSku, 1, row++);

        form.add(new Label("Barcode"), 0, row);
        form.add(txtBarcode, 1, row++);

        // ===== CLASSIFICATION =====
        form.add(section("Classification"), 0, row, 2, 1); row++;

        form.add(new Label("Brand"), 0, row);
        form.add(txtBrand, 1, row++);

        form.add(new Label("Category"), 0, row);
        form.add(txtCategory, 1, row++);

        // ===== PRICING =====
        form.add(section("Pricing"), 0, row, 2, 1); row++;

        form.add(new Label("Selling Price *"), 0, row);
        form.add(txtPrice, 1, row++);

        // ===== SYSTEM =====
        form.add(section("System"), 0, row, 2, 1); row++;

        form.add(new Label("Status"), 0, row);
        form.add(cbStatus, 1, row++);

        form.add(new Label("Description"), 0, row);
        form.add(txtDescription, 1, row++);

        // ================= BUTTONS =================
        Button btnSave = new Button("Save");
        Button btnCancel = new Button("Cancel");
        Button btnChooseImage = new Button("Choose Image");
        btnSave.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white;");
        btnCancel.setStyle("-fx-background-color: #e5e7eb;");

        btnSave.setOnAction(e -> {
            if (validate()) {
                saved = true;
                close();
            }
        });

        
        
        imageView.setFitWidth(150);
        imageView.setFitHeight(150);
        imageView.setPreserveRatio(true);

        VBox imageBox = new VBox(10, imageView, btnChooseImage);
        imageBox.setAlignment(Pos.CENTER);
        
        
        btnCancel.setOnAction(e -> close());
        btnChooseImage.setOnAction(e -> {

            FileChooser chooser = new FileChooser();

            chooser.setTitle("Choose Product Image");

            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(
                            "Image Files",
                            "*.png",
                            "*.jpg",
                            "*.jpeg",
                            "*.gif"
                    )
            );

            File file = chooser.showOpenDialog(this);

            if (file != null) {

                imageUrl = file.toURI().toString();

                imageView.setImage(new Image(imageUrl));
            }

        });

        HBox buttons = new HBox(10, btnCancel, btnSave);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        root.getChildren().addAll(title, form, buttons);

        setScene(new Scene(root, 520, 600));
    }


    // ================= SECTION LABEL =================
    private Label section(String text) {
        Label lb = new Label(text);
        lb.setStyle("-fx-font-weight: bold; -fx-text-fill: #374151; -fx-padding: 10 0 5 0;");
        return lb;
    }

    // ================= WIDTH HELPER =================
    private void setFieldWidth(double w) {
        txtName.setPrefWidth(w);
        txtSku.setPrefWidth(w);
        txtBarcode.setPrefWidth(w);
        txtBrand.setPrefWidth(w);
        txtCategory.setPrefWidth(w);
        txtPrice.setPrefWidth(w);
        cbStatus.setPrefWidth(w);
        txtDescription.setPrefWidth(w);
    }

    // ================= SET PRODUCT (EDIT MODE) =================
    public void setProduct(Product product) {
        this.product = product;

        if (product != null) {
            txtName.setText(product.getName());
            txtSku.setText(product.getSku());
            txtBarcode.setText(product.getBarcode());
            txtBrand.setText(product.getBrand());
            txtCategory.setText(product.getCategory());
            txtPrice.setText(product.getSellingPrice() != null ? product.getSellingPrice().toString() : "");
            cbStatus.setValue(product.getStatus());
            txtDescription.setText(product.getDescription());
            
            if(product.getImageUrl()!=null){

                imageUrl = product.getImageUrl();

                imageView.setImage(new Image(imageUrl));

            }
        }
    }

    // ================= GET RESULT =================
    public boolean isSaved() {
        return saved;
    }

    public Product getProduct() {
        if (product == null) product = new Product();

        product.setName(txtName.getText());
        product.setSku(txtSku.getText());
        product.setBarcode(txtBarcode.getText());
        product.setBrand(txtBrand.getText());
        product.setCategory(txtCategory.getText());

        product.setSellingPrice(new BigDecimal(txtPrice.getText()));
        product.setStatus(cbStatus.getValue());
        product.setDescription(txtDescription.getText());
        product.setImageUrl(imageUrl);
        return product;
    }

    // ================= VALIDATION =================
    private boolean validate() {

        if (txtName.getText().isBlank()) {
            showError("Product name is required");
            return false;
        }

        if (txtSku.getText().isBlank()) {
            showError("SKU is required");
            return false;
        }

        if (txtPrice.getText().isBlank()) {
            showError("Price is required");
            return false;
        }

        try {
            new BigDecimal(txtPrice.getText());
        } catch (Exception e) {
            showError("Price must be a valid number");
            return false;
        }

        return true;
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Validation Error");
        alert.setContentText(msg);
        alert.showAndWait();
    }
}