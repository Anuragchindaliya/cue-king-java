package com.cue_king.cueking.product;


//import com.cue_king.cueking.product.ProductResponseDTO;
import com.cue_king.cueking.product.ProductEntity;
import com.cue_king.cueking.product.ProductMapper;
import com.cue_king.cueking.product.ProductRepository;
import lombok.RequiredArgsConstructor;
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
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return ProductMapper.toDTO(product);
    }
}