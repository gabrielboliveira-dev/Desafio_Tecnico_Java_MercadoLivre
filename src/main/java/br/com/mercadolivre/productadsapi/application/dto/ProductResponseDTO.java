package br.com.mercadolivre.productadsapi.application.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ProductResponseDTO {

    private UUID id;
    private String name;
    private String description;
    private String category;
    private BigDecimal price;
}