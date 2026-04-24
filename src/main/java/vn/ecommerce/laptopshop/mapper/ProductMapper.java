package vn.ecommerce.laptopshop.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import vn.ecommerce.laptopshop.domain.Product;
import vn.ecommerce.laptopshop.domain.dto.ProductDTO;
import vn.ecommerce.laptopshop.domain.dto.ProductReadDTO;

@Component
public class ProductMapper {

    public ProductDTO toDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setImage(product.getImage());
        dto.setDetailDesc(product.getDetailDesc());
        dto.setShortDesc(product.getShortDesc());
        dto.setQuantity(product.getQuantity());
        dto.setSold(product.getSold());
        dto.setFactory(product.getFactory());
        dto.setTarget(product.getTarget());
        return dto;
    }

    public ProductReadDTO toReadDTO(Product product) {
        ProductReadDTO dto = new ProductReadDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setImage(product.getImage());
        dto.setDetailDesc(product.getDetailDesc());
        dto.setShortDesc(product.getShortDesc());
        dto.setQuantity(product.getQuantity());
        dto.setSold(product.getSold());
        dto.setFactory(product.getFactory());
        dto.setTarget(product.getTarget());
        return dto;
    }

    public List<ProductReadDTO> toReadDTOList(List<Product> products) {
        return products.stream().map(this::toReadDTO).collect(Collectors.toList());
    }

    public void applyUpdate(Product target, ProductDTO dto) {
        target.setName(dto.getName());
        target.setPrice(dto.getPrice());
        target.setQuantity(dto.getQuantity());
        target.setDetailDesc(dto.getDetailDesc());
        target.setShortDesc(dto.getShortDesc());
        target.setFactory(dto.getFactory());
        target.setTarget(dto.getTarget());
    }

    public Product toEntity(ProductDTO dto) {
        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setImage(dto.getImage());
        product.setDetailDesc(dto.getDetailDesc());
        product.setShortDesc(dto.getShortDesc());
        product.setQuantity(dto.getQuantity());
        product.setSold(dto.getSold());
        product.setFactory(dto.getFactory());
        product.setTarget(dto.getTarget());
        return product;
    }
}