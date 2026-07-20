package com.hkt.erp_pos.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.hkt.erp_pos.enums.ProductStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * SKU nội bộ
     * Ví dụ: IP16-128-BLK
     */
    @Column(nullable = false, unique = true, length = 100)
    private String sku;

    /**
     * Barcode sản phẩm
     */
    @Column(unique = true, length = 100)
    private String barcode;

    /**
     * Tên sản phẩm
     */
    @Column(nullable = false, length = 255)
    private String name;

    /**
     * Thương hiệu
     * Tạm lưu String.
     * Sau này sẽ đổi sang @ManyToOne Brand.
     */
    @Column(length = 100)
    private String brand;

    /**
     * Danh mục
     * Tạm lưu String.
     * Sau này sẽ đổi sang @ManyToOne Category.
     */
    @Column(length = 100)
    private String category;

    /**
     * Giá bán
     */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal sellingPrice;

    /**
     * Mô tả
     */
    @Column(length = 2000)
    private String description;

    /**
     * Trạng thái
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status = ProductStatus.ACTIVE;

    /**
     * Đường dẫn ảnh
     */
    @Column(length = 500)
    private String imageUrl;

    /**
     * Thời gian tạo
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Thời gian cập nhật
     */
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public Product() {
    }

    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // ================= Getter & Setter =================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(BigDecimal sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public void setStatus(ProductStatus status) {
        this.status = status;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {
        return name;
    }
}