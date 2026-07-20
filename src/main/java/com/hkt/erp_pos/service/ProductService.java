package com.hkt.erp_pos.service;

import java.util.List;

import com.hkt.erp_pos.enums.ProductStatus;
import com.hkt.erp_pos.model.Product;

public interface ProductService {

    /**
     * Lấy tất cả sản phẩm
     */
    List<Product> findAll();

    /**
     * Tìm sản phẩm theo ID
     */
    Product findById(Long id);

    /**
     * Thêm sản phẩm mới
     */
    Product addProduct(Product product);

    /**
     * Cập nhật sản phẩm
     */
    Product updateProduct(Product product);

    /**
     * Xóa sản phẩm
     */
    void deleteProduct(Long id);

    /**
     * Tìm kiếm theo tên
     */
    List<Product> search(String keyword);

    /**
     * Kiểm tra SKU đã tồn tại chưa
     */
    boolean existsSku(String sku);

    /**
     * Kiểm tra Barcode đã tồn tại chưa
     */
    boolean existsBarcode(String barcode);

    /**
     * Đếm tổng số sản phẩm
     */
    long countProducts();
    List<Product> filter(
            String keyword,
            String brand,
            String category,
            ProductStatus status
    );
}