package com.cue_king.cueking.product;

public class ProductMapper {
    public static ProductResponseDTO toDTO(ProductEntity entity) {
        return ProductResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .price(entity.getPrice())
                .build();
    }
}
