package com.hkt.erp_pos.ui.product;

import com.hkt.erp_pos.model.Product;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import java.text.NumberFormat;
import java.util.Locale;
public class ProductDetailPane extends BorderPane {

    private final ImageView imageView = new ImageView();

    private final Label lblName = new Label("-");
    private final Label lblSku = new Label("-");
    private final Label lblBarcode = new Label("-");
    private final Label lblBrand = new Label("-");
    private final Label lblCategory = new Label("-");
    private final Label lblPrice = new Label("-");
    private final Label lblStock = new Label("-");
    private final Label lblStatus = new Label("-");
    private final Label lblDescription = new Label("-");

    private final Button btnEdit = new Button("Edit");
    private final Button btnDelete = new Button("Delete");
    private final Button btnHistory = new Button("History");

    public ProductDetailPane() {

        getStyleClass().add("product-detail-pane");

        setPadding(new Insets(20));
        setPrefWidth(360);
        setMinWidth(360);

        Label title = new Label("Product Detail");
        title.getStyleClass().add("detail-title");

        BorderPane.setMargin(title, new Insets(0,0,15,0));
        setTop(title);

        imageView.setFitWidth(180);
        imageView.setFitHeight(180);
        imageView.setPreserveRatio(true);

        VBox imageBox = new VBox(imageView);
        imageBox.getStyleClass().add("detail-image-box");
        imageBox.setAlignment(Pos.CENTER);

        GridPane info = new GridPane();
        info.getStyleClass().add("detail-grid");
        info.setHgap(15);
        info.setVgap(12);
        int r=0;

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPrefWidth(120);
        col1.setMinWidth(120);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        col2.setFillWidth(true);

        info.getColumnConstraints().addAll(col1, col2);

     

        addRow(info, r++, "Name", lblName);
        addRow(info, r++, "SKU", lblSku);
        addRow(info, r++, "Barcode", lblBarcode);
        addRow(info, r++, "Brand", lblBrand);
        addRow(info, r++, "Category", lblCategory);
        addRow(info, r++, "Selling Price", lblPrice);
        addRow(info, r++, "Current Stock", lblStock);
        addRow(info, r++, "Status", lblStatus);

        lblDescription.setWrapText(true);
        addRow(info, r++, "Description", lblDescription);

        VBox center = new VBox(15,imageBox,new Separator(),info);

        ScrollPane scroll = new ScrollPane(center);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        setCenter(scroll);

        btnEdit.setPrefWidth(90);
        btnDelete.setPrefWidth(90);
        btnHistory.setPrefWidth(90);

        btnEdit.getStyleClass().add("edit-btn");
        btnDelete.getStyleClass().add("delete-btn");
        btnHistory.getStyleClass().add("history-btn");

        HBox buttons = new HBox(10,btnEdit,btnDelete,btnHistory);
        buttons.setAlignment(Pos.CENTER);

        buttons.setPadding(new Insets(15,0,0,0));

        setBottom(buttons);

        clear();
    }

    public void setProduct(Product p){

        if(p==null){
            clear();
            return;
        }

        lblName.setText(value(p.getName()));
        lblSku.setText(value(p.getSku()));
        lblBarcode.setText(value(p.getBarcode()));
        lblBrand.setText(value(p.getBrand()));
        lblCategory.setText(value(p.getCategory()));

        NumberFormat currencyFormat = NumberFormat.getNumberInstance(new Locale("vi", "VN"));

        lblPrice.setText(
                p.getSellingPrice() == null
                        ? "-"
                        : currencyFormat.format(p.getSellingPrice()) + " ₫"
        );

        lblStock.setText("--");

        lblStatus.setText(
                p.getStatus()==null
                        ? "-"
                        : p.getStatus().name()
        );

        lblDescription.setText(value(p.getDescription()));
        if (p.getImageUrl() != null
                && !p.getImageUrl().isBlank()) {

            try {

                imageView.setImage(new Image(p.getImageUrl()));

            } catch (Exception ex) {

                imageView.setImage(null);

            }

        } else {

            imageView.setImage(null);

        }
    }

    public void clear(){

        lblName.setText("-");
        lblSku.setText("-");
        lblBarcode.setText("-");
        lblBrand.setText("-");
        lblCategory.setText("-");
        lblPrice.setText("-");
        lblStock.setText("-");
        lblStatus.setText("-");
        lblDescription.setText("Select a product");

        imageView.setImage(null);
    }

    private String value(String s){
        return s==null || s.isBlank() ? "-" : s;
    }

    public Button getBtnEdit(){
        return btnEdit;
    }

    public Button getBtnDelete(){
        return btnDelete;
    }

    public Button getBtnHistory(){
        return btnHistory;
    }
    private void addRow(GridPane grid, int row, String title, Label value) {

        Label label = new Label(title);
        label.getStyleClass().add("detail-label");

        value.getStyleClass().add("detail-value");
        value.setMaxWidth(Double.MAX_VALUE);

        grid.add(label, 0, row);
        grid.add(value, 1, row);
    }
}