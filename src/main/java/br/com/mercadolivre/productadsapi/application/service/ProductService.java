package br.com.mercadolivre.productadsapi.application.service;

import br.com.mercadolivre.productadsapi.application.dto.CreateProductRequestDTO;
import br.com.mercadolivre.productadsapi.application.dto.ProductResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.UUID;

public interface ProductService {

    ProductResponseDTO createProduct(CreateProductRequestDTO requestDTO);

    ProductResponseDTO getProductById(UUID id);

    void deleteProduct(UUID id);

    Page<ProductResponseDTO> findAllProducts(String category,
                                             BigDecimal minPrice,
                                             BigDecimal maxPrice,
                                             Pageable pageable);
}