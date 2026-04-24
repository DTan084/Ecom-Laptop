package vn.ecommerce.laptopshop.service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import vn.ecommerce.laptopshop.domain.Product;
import vn.ecommerce.laptopshop.domain.constant.PriceRange;
import vn.ecommerce.laptopshop.domain.dto.ProductCriteriaDTO;
import vn.ecommerce.laptopshop.repository.ProductRepository;
import vn.ecommerce.laptopshop.service.specification.ProductSpecs;

@Service
public class ProductService implements IProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public Product createProduct(Product pr) {
        return this.productRepository.save(Objects.requireNonNull(pr));
    }

    @Override
    public Page<Product> fetchProducts(Pageable page) {
        return this.productRepository.findAll(Objects.requireNonNull(page));
    }

    @Override
    public Page<Product> fetchProductsWithSpec(Pageable page, ProductCriteriaDTO productCriteriaDTO) {
        page = Objects.requireNonNull(page);
        if (productCriteriaDTO.getTarget() == null
                && productCriteriaDTO.getFactory() == null
                && productCriteriaDTO.getPrice() == null) {
            return this.productRepository.findAll(page);
        }

        Specification<Product> combinedSpec = Specification.where(null);

        if (productCriteriaDTO.getTarget() != null && productCriteriaDTO.getTarget().isPresent()) {
            Specification<Product> currentSpecs = ProductSpecs.matchListTarget(productCriteriaDTO.getTarget().get());
            combinedSpec = combinedSpec.and(currentSpecs);
        }
        if (productCriteriaDTO.getFactory() != null && productCriteriaDTO.getFactory().isPresent()) {
            Specification<Product> currentSpecs = ProductSpecs.matchListFactory(productCriteriaDTO.getFactory().get());
            combinedSpec = combinedSpec.and(currentSpecs);
        }

        if (productCriteriaDTO.getPrice() != null && productCriteriaDTO.getPrice().isPresent()) {
            Specification<Product> currentSpecs = this.buildPriceSpecification(productCriteriaDTO.getPrice().get());
            combinedSpec = combinedSpec.and(currentSpecs);
        }

        return this.productRepository.findAll(combinedSpec, page);
    }

    // case 6
    @Override
    public Specification<Product> buildPriceSpecification(List<String> price) {
        Specification<Product> combinedSpec = Specification.where(null); // disconjunction
        for (String p : price) {
            PriceRange priceRange = PriceRange.fromSlug(p).orElse(null);
            if (priceRange != null) {
                Specification<Product> rangeSpec = ProductSpecs.matchMultiplePrice(priceRange.getMin(),
                        priceRange.getMax());
                combinedSpec = combinedSpec.or(rangeSpec);
            }
        }

        return combinedSpec;
    }

    @Override
    public Optional<Product> fetchProductById(long id) {
        return this.productRepository.findById(id);
    }

    @Override
    @Transactional
    public void deleteProduct(long id) {
        this.productRepository.deleteById(id);
    }

}

