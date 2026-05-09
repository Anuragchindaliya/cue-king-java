package com.cue_king.cueking.product;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    Page<ProductEntity> findByNameContainingIgnoreCaseAndPriceBetween(
            String name,
            Double minPrice,
            Double maxPrice,
            Pageable pageable
    );
}
