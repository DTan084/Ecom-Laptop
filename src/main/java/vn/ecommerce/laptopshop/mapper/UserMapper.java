package vn.ecommerce.laptopshop.mapper;

import org.springframework.stereotype.Component;

import vn.ecommerce.laptopshop.domain.Role;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.dto.UserCreateDTO;
import vn.ecommerce.laptopshop.domain.dto.UserReadDTO;
import vn.ecommerce.laptopshop.domain.dto.UserUpdateDTO;

@Component
public class UserMapper {

    public User toEntity(UserCreateDTO dto) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setFullName(dto.getFullName());
        user.setAddress(dto.getAddress());
        user.setPhone(dto.getPhone());
        user.setAvatar(dto.getAvatar());

        Role role = new Role();
        role.setName(dto.getRoleName());
        user.setRole(role);

        return user;
    }

    public UserReadDTO toReadDTO(User user) {
        UserReadDTO dto = new UserReadDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setAddress(user.getAddress());
        dto.setPhone(user.getPhone());
        dto.setAvatar(user.getAvatar());
        if (user.getRole() != null) {
            dto.setRoleName(user.getRole().getName());
        }
        return dto;
    }

    public UserUpdateDTO toUpdateDTO(User user) {
        UserUpdateDTO dto = new UserUpdateDTO();
        dto.setId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setAddress(user.getAddress());
        dto.setPhone(user.getPhone());
        return dto;
    }

    public void applyUpdate(User target, UserUpdateDTO updateDTO) {
        target.setFullName(updateDTO.getFullName());
        target.setAddress(updateDTO.getAddress());
        target.setPhone(updateDTO.getPhone());
    }
}