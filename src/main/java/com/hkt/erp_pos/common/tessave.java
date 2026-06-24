package com.hkt.erp_pos.common;

import com.hkt.erp_pos.model.Product;
import com.hkt.erp_pos.repository.ProductRepository;

public class tessave {

	public static void main(String[] args) {

        ProductRepository productRepository = new ProductRepository();

        Product product = new Product(
                0, "Bánh Oreo",
                12000,
                50,
                "Bánh quy"
        );

        boolean result = productRepository.save(product);

        if (result) {
            System.out.println("Thêm sản phẩm thành công!");
        } else {
            System.out.println("Thêm sản phẩm thất bại!");
        }
    }
}