package vn.ecommerce.laptopshop.mapper;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import vn.ecommerce.laptopshop.domain.Cart;
import vn.ecommerce.laptopshop.domain.CartDetail;
import vn.ecommerce.laptopshop.domain.dto.CartDetailReadDTO;
import vn.ecommerce.laptopshop.domain.dto.CartDetailUpdateDTO;
import vn.ecommerce.laptopshop.domain.dto.CartReadDTO;
import vn.ecommerce.laptopshop.domain.dto.CartUpdateDTO;

@Component
public class CartMapper {

    public CartDetailReadDTO toReadDTO(CartDetail cartDetail) {
        CartDetailReadDTO dto = new CartDetailReadDTO();
        dto.setId(cartDetail.getId());
        dto.setPrice(cartDetail.getPrice());
        dto.setQuantity(cartDetail.getQuantity());
        if (cartDetail.getProduct() != null) {
            dto.setProductId(cartDetail.getProduct().getId());
            dto.setProductName(cartDetail.getProduct().getName());
            dto.setProductImage(cartDetail.getProduct().getImage());
        }
        return dto;
    }

    public List<CartDetailReadDTO> toReadDTOList(List<CartDetail> cartDetails) {
        if (cartDetails == null) {
            return Collections.emptyList();
        }
        return cartDetails.stream().map(this::toReadDTO).collect(Collectors.toList());
    }

    public CartReadDTO toReadDTO(Cart cart) {
        CartReadDTO dto = new CartReadDTO();
        if (cart == null) {
            return dto;
        }
        dto.setId(cart.getId());
        dto.setSum(cart.getSum());
        List<CartDetailReadDTO> details = toReadDTOList(cart.getCartDetails());
        dto.setCartDetails(details);
        double totalPrice = details.stream().mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();
        dto.setTotalPrice(totalPrice);
        return dto;
    }

    public CartUpdateDTO toUpdateDTO(Cart cart) {
        CartUpdateDTO updateDTO = new CartUpdateDTO();
        if (cart == null || cart.getCartDetails() == null) {
            return updateDTO;
        }
        List<CartDetailUpdateDTO> details = cart.getCartDetails().stream().map(detail -> {
            CartDetailUpdateDTO dto = new CartDetailUpdateDTO();
            dto.setId(detail.getId());
            dto.setQuantity(detail.getQuantity());
            return dto;
        }).collect(Collectors.toList());
        updateDTO.setCartDetails(details);
        return updateDTO;
    }
}
