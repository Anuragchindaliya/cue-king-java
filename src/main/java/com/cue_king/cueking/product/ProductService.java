package com.cue_king.cueking.product;


import com.cue_king.cueking.product.ProductResponseDTO;
import com.cue_king.cueking.common.exception.CustomException;
import com.cue_king.cueking.product.ProductEntity;
import com.cue_king.cueking.product.ProductMapper;
import com.cue_king.cueking.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // GET ALL PRODUCTS
    public List<ProductResponseDTO> getAllProducts() {
        List<ProductEntity> products = productRepository.findAll();

        return products.stream()
                .map(ProductMapper::toDTO)
                .collect(Collectors.toList());
    }

    // GET PRODUCT BY ID
    public ProductResponseDTO getProductById(Long id) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new CustomException("PROD_404", "Product not found"));

        return ProductMapper.toDTO(product);
    }

    // CREATE
    public ProductResponseDTO createProduct(ProductEntity product) {
        return ProductMapper.toDTO(productRepository.save(product));
    }

    // PAGINATION + FILTER
    public Page<ProductResponseDTO> getProducts(
            String name,
            Double minPrice,
            Double maxPrice,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        Page<ProductEntity> productPage =
                productRepository.findByNameContainingIgnoreCaseAndPriceBetween(
                        name == null ? "" : name,
                        minPrice == null ? 0 : minPrice,
                        maxPrice == null ? Double.MAX_VALUE : maxPrice,
                        pageable
                );

        return productPage.map(ProductMapper::toDTO);
    }

    // UPDATE
    public ProductResponseDTO updateProduct(Long id, ProductEntity updated) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new CustomException("PROD_404", "Product not found"));

        product.setName(updated.getName());
        product.setDescription(updated.getDescription());
        product.setPrice(updated.getPrice());
        product.setQuantity(updated.getQuantity());

        return ProductMapper.toDTO(productRepository.save(product));
    }

    // DELETE
    public void deleteProduct(Long id) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new CustomException("PROD_404", "Product not found"));

        productRepository.delete(product);
    }
}