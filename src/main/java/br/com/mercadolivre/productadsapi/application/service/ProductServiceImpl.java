package br.com.mercadolivre.productadsapi.application.service;

import br.com.mercadolivre.productadsapi.application.dto.CreateProductRequestDTO;
import br.com.mercadolivre.productadsapi.application.dto.ProductResponseDTO;
import br.com.mercadolivre.productadsapi.application.exception.ResourceNotFoundException;
import br.com.mercadolivre.productadsapi.domain.entity.Product;
import br.com.mercadolivre.productadsapi.domain.repository.ProductRepository;
import br.com.mercadolivre.productadsapi.domain.specification.ProductSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    @Transactional
    public ProductResponseDTO createProduct(CreateProductRequestDTO requestDTO) {
        Product product = mapToEntity(requestDTO);
        Product savedProduct = productRepository.save(product);
        return mapToResponseDTO(savedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDTO getProductById(UUID id) {
        Product product = findProductById(id);
        return mapToResponseDTO(product);
    }

    @Override
    @Transactional
    public void deleteProduct(UUID id) {
        findProductById(id);
        productRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDTO> findAllProducts(String category,
                                                    BigDecimal minPrice,
                                                    BigDecimal maxPrice,
                                                    Pageable pageable) {

        Specification<Product> spec = ProductSpecification.build(category, minPrice, maxPrice);

        Page<Product> productPage = productRepository.findAll(spec, pageable);

        return productPage.map(this::mapToResponseDTO);
    }

    private Product findProductById(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado com ID: " + id));
    }

    private Product mapToEntity(CreateProductRequestDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        return product;
    }

    private ProductResponseDTO mapToResponseDTO(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setCategory(product.getCategory());
        dto.setPrice(product.getPrice());
        return dto;
    }
}