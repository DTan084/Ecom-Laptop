package vn.ecommerce.laptopshop.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import vn.ecommerce.laptopshop.domain.Role;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.dto.RegisterDTO;
import vn.ecommerce.laptopshop.domain.dto.UserUpdateDTO;

public interface IUserService {
    Page<User> getAllUsers(Pageable page);

    List<User> getAllUsersByEmail(String email);

    User handleSaveUser(User user);

    User getUserById(long id);

    User fetchUserById(long id);

    User updateUser(UserUpdateDTO userUpdateDTO);

    void deleteAUser(long id);

    Role getRoleByName(String name);

    User registerDTOtoUser(RegisterDTO registerDTO);

    boolean checkEmailExist(String email);

    User getUserByEmail(String email);
}
