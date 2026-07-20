package com.hkt.erp_pos.ui.menu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hkt.erp_pos.common.SceneManager;
import com.hkt.erp_pos.model.User;
import com.hkt.erp_pos.security.PermissionService;
import com.hkt.erp_pos.ui.login.LoginView;
import com.hkt.erp_pos.ui.product.ProductView;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import com.hkt.erp_pos.ui.user.UserView;
@Component
public class MenuBuilder {

    @Autowired
    private PermissionService permissionService;

    @Autowired
    private SceneManager sceneManager;

    private Button activeButton;

    private boolean collapsed = false;

    private final double EXPANDED_WIDTH = 220;
    private final double COLLAPSED_WIDTH = 60;

    // ================= BUILD MENU =================
    public VBox build(User user) {

        VBox menu = new VBox(6);
        menu.getStyleClass().add("erp-sidebar");

        menu.setPrefWidth(EXPANDED_WIDTH);

        menu.getChildren().add(buildUserHeader(user));

        // Dashboard
        menu.getChildren().add(createItem("🏠 Dashboard", () -> {
            setActive(null);
            System.out.println("OPEN DASHBOARD");
        }));

        // Products
        if (permissionService.hasPermission(user, "PRODUCT_VIEW")) {

            VBox productSub = createSubMenu();

            final Button[] productListBtn = new Button[1];

            productListBtn[0] = createSubItem("📦 Product List", () -> {
                sceneManager.switchScene(ProductView.class);
                setActiveButton(productListBtn[0]);
            });

            Button createProductBtn = createSubItem("➕ Create Product", () -> {
                System.out.println("OPEN CREATE PRODUCT");
            });

            productSub.getChildren().addAll(
                    productListBtn[0],
                    createProductBtn
            );

            Button header = createHeader("📦 Products", productSub);

            menu.getChildren().addAll(header, productSub);
        }

        // Users
        if (permissionService.hasPermission(user, "USER_VIEW")) {

            VBox userSub = createSubMenu();

            final Button[] userListBtn = new Button[1];

            userListBtn[0] = createSubItem("👤 User List", () -> {
                sceneManager.switchScene(UserView.class);
                setActiveButton(userListBtn[0]);
            });

            Button createUserBtn = createSubItem("➕ Create User", () -> {
                System.out.println("OPEN CREATE USER");
            });

            userSub.getChildren().addAll(
                    userListBtn[0],
                    createUserBtn
            );
            Button header = createHeader("👤 Users", userSub);

            menu.getChildren().addAll(header, userSub);
        }

        // Reports
        if (permissionService.hasPermission(user, "REPORT_VIEW")) {

            VBox reportSub = createSubMenu();

            reportSub.getChildren().addAll(
                    createSubItem("📊 Revenue", () -> {}),
                    createSubItem("📈 Analytics", () -> {})
            );

            Button header = createHeader("📊 Reports", reportSub);

            menu.getChildren().addAll(header, reportSub);
        }

        // Logout
        menu.getChildren().add(
                createItem("🚪 Logout", () -> {
                    sceneManager.switchScene(LoginView.class);
                    setActive(null);
                })
        );

        return menu;
    }
    // ================= USER HEADER =================
    private VBox buildUserHeader(User user) {

        Label name = new Label("👤 " + user.getUsername());
        Label role = new Label("Role: " + user.getRole());

        VBox box = new VBox(2, name, role);
        box.getStyleClass().add("erp-sidebar-user");

        return box;
    }
    // ================= HEADER =================
    private Button createHeader(String title, VBox subMenu) {

        Button btn = new Button("▶ " + title);

        btn.setMaxWidth(Double.MAX_VALUE);

        btn.getStyleClass().add("erp-sidebar-header");

        btn.setFocusTraversable(false);

        btn.setOnAction(e -> toggleSubMenu(btn, subMenu, title));

        return btn;
    }

    private void toggleSubMenu(Button btn, VBox subMenu, String title) {

        boolean show = !subMenu.isVisible();

        subMenu.setVisible(show);
        subMenu.setManaged(show);

        btn.setText((show ? "▼ " : "▶ ") + title);
    }

    // ================= ITEM =================
    private Button createItem(String name, Runnable action) {

        Button btn = new Button(name);

        btn.setMaxWidth(Double.MAX_VALUE);

        btn.getStyleClass().add("erp-sidebar-item");

        btn.setFocusTraversable(false);

        btn.setOnAction(e -> {
            action.run();
            setActiveButton(btn);
        });

        return btn;
    }
    // ================= SUB ITEM =================
    private Button createSubItem(String name, Runnable action) {

        Button btn = new Button("   " + name);

        btn.setMaxWidth(Double.MAX_VALUE);

        btn.getStyleClass().add("erp-sidebar-subitem");

        btn.setFocusTraversable(false);

        btn.setOnAction(e -> {
            action.run();
            setActiveButton(btn);
        });

        return btn;
    }

    // ================= SUB MENU =================
    private VBox createSubMenu() {

        VBox box = new VBox(3);

        box.getStyleClass().add("erp-sidebar-submenu");

        box.setVisible(false);
        box.setManaged(false);

        return box;
    }

    // ================= ACTIVE STATE =================
    private void setActiveButton(Button btn) {

        if (activeButton != null) {
            activeButton.getStyleClass().remove("erp-sidebar-active");
        }

        activeButton = btn;

        if (activeButton != null) {
            activeButton.getStyleClass().add("erp-sidebar-active");
        }
    }

    private void setActive(String ignore) {

        if (activeButton != null) {
            activeButton.getStyleClass().remove("erp-sidebar-active");
            activeButton = null;
        }
    }

    // ================= HOVER =================
    private void addHoverEffect(Button btn) {

        btn.setOnMouseEntered(e -> {
            if (btn != activeButton) {
            }
        });

        btn.setOnMouseExited(e -> {
            if (btn != activeButton) {
                btn.setStyle("");
            }
        });
    }

    // ================= COLLAPSE ANIMATION =================
    public void toggleSidebar(VBox sidebar) {

        double from = collapsed ? COLLAPSED_WIDTH : EXPANDED_WIDTH;
        double to = collapsed ? EXPANDED_WIDTH : COLLAPSED_WIDTH;

        Timeline tl = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(sidebar.prefWidthProperty(), from)
                ),
                new KeyFrame(Duration.millis(250),
                        new KeyValue(sidebar.prefWidthProperty(), to)
                )
        );

        tl.play();

        collapsed = !collapsed;

        // hide text when collapsed
        for (Node node : sidebar.getChildren()) {
            node.setVisible(true);
        }
    }
}