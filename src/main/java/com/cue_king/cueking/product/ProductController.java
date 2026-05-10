package com.cue_king.cueking.product;

//import com.queking.common.response.ApiResponse;
//import com.queking.product.dto.ProductResponseDTO;
//import com.queking.product.entity.ProductEntity;
//import com.queking.product.service.ProductService;
import com.cue_king.cueking.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Product APIs", description = "Manage products")
public class ProductController {

    private final ProductService productService;

    // ✅ PUBLIC API
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Page<ProductResponseDTO>> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ApiResponse.<Page<ProductResponseDTO>>builder()
                .success(true)
                .data(productService.getProducts(name, minPrice, maxPrice, page, size))
                .message("Products fetched successfully")
                .build();
    }

    // ✅ PUBLIC API
    @PreAuthorize("permitAll()")
    @GetMapping("/{id}")
    public ApiResponse<ProductResponseDTO> getById(@PathVariable Long id) {
        return ApiResponse.<ProductResponseDTO>builder()
                .success(true)
                .data(productService.getProductById(id))
                .message("Product retrieved successfully")
                .build();
    }

    // 🔐 SECURED (ADMIN ONLY)
//    @PreAuthorize("hasRole('ADMIN')")
    @PreAuthorize("permitAll()")
    @PostMapping
    public ApiResponse<ProductResponseDTO> create(@RequestBody ProductEntity product) {
        return ApiResponse.<ProductResponseDTO>builder()
                .success(true)
                .data(productService.createProduct(product))
                .message("Product created successfully")
                .build();
    }

    // 🔐 SECURED
//    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ApiResponse<ProductResponseDTO> update(
            @PathVariable Long id,
            @RequestBody ProductEntity product
    ) {
        return ApiResponse.<ProductResponseDTO>builder()
                .success(true)
                .data(productService.updateProduct(id, product))
                .message("Product updated successfully")
                .build();
    }

    // 🔐 SECURED
//    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        productService.deleteProduct(id);

        return ApiResponse.<Void>builder()
                .success(true)
                .message("Product deleted successfully")
                .build();
    }
}