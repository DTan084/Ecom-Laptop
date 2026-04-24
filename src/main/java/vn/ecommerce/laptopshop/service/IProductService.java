package vn.ecommerce.laptopshop.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import vn.ecommerce.laptopshop.domain.Product;
import vn.ecommerce.laptopshop.domain.dto.ProductCriteriaDTO;

public interface IProductService {
    Product createProduct(Product pr);

    Page<Product> fetchProducts(Pageable page);

    Page<Product> fetchProductsWithSpec(Pageable page, ProductCriteriaDTO productCriteriaDTO);

    Specification<Product> buildPriceSpecification(List<String> price);

    Optional<Product> fetchProductById(long id);

    void deleteProduct(long id);
}
