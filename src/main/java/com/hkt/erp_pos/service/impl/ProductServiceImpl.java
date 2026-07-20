package com.hkt.erp_pos.service.impl;
import com.hkt.erp_pos.enums.ProductStatus;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hkt.erp_pos.model.Product;
import com.hkt.erp_pos.repository.ProductRepository;
import com.hkt.erp_pos.service.ProductService;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll();
    }

    @Override
    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found."));
    }

    @Override
    public Product addProduct(Product product) {

        validateProduct(product);

        if (existsSku(product.getSku())) {
            throw new RuntimeException("SKU already exists.");
        }

        if (product.getBarcode() != null
                && !product.getBarcode().isBlank()
                && existsBarcode(product.getBarcode())) {

            throw new RuntimeException("Barcode already exists.");
        }

        return repository.save(product);
    }

    @Override
    public Product updateProduct(Product product) {

        Product old = findById(product.getId());

        validateProduct(product);

        if (!old.getSku().equals(product.getSku())
                && existsSku(product.getSku())) {

            throw new RuntimeException("SKU already exists.");
        }

        if (product.getBarcode() != null
                && !product.getBarcode().isBlank()) {

            if (!product.getBarcode().equals(old.getBarcode())
                    && existsBarcode(product.getBarcode())) {

                throw new RuntimeException("Barcode already exists.");
            }
        }

        return repository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {

        Product product = findById(id);

        repository.delete(product);
    }

    @Override
    public List<Product> search(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return repository.findAll();
        }

        return repository.findByNameContainingIgnoreCase(keyword.trim());
    }

    @Override
    public boolean existsSku(String sku) {

        return repository.existsBySku(sku);
    }

    @Override
    public boolean existsBarcode(String barcode) {

        return repository.existsByBarcode(barcode);
    }

    @Override
    public long countProducts() {

        return repository.count();
    }

    /**
     * Validate Product
     */
    private void validateProduct(Product product) {

        if (product == null) {
            throw new RuntimeException("Product is null.");
        }

        if (product.getName() == null
                || product.getName().isBlank()) {

            throw new RuntimeException("Product name is required.");
        }

        if (product.getSku() == null
                || product.getSku().isBlank()) {

            throw new RuntimeException("SKU is required.");
        }

        if (product.getSellingPrice() == null
                || product.getSellingPrice().signum() <= 0) {

            throw new RuntimeException("Selling price must be greater than zero.");
        }

        if (product.getStatus() == null) {
            throw new RuntimeException("Status is required.");
        }
    }
    @Override
    public List<Product> filter(
            String keyword,
            String brand,
            String category,
            ProductStatus status) {

        return repository.findAll().stream()

                // Keyword
                .filter(p -> keyword == null
                        || keyword.isBlank()
                        || p.getName().toLowerCase()
                                .contains(keyword.trim().toLowerCase()))

                // Brand
                .filter(p -> brand == null
                        || brand.isBlank()
                        || brand.equals("All")
                        || brand.equals(p.getBrand()))

                // Category
                .filter(p -> category == null
                        || category.isBlank()
                        || category.equals("All")
                        || category.equals(p.getCategory()))

                // Status
                .filter(p -> status == null
                        || status == p.getStatus())

                .toList();
    }
}