package vn.ecommerce.laptopshop.service;

import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.dto.RegisterDTO;
import vn.ecommerce.laptopshop.domain.dto.UserCreateDTO;

public interface IUserRegistrationService {
    User registerCustomer(RegisterDTO registerDTO);

    User createAdminUser(UserCreateDTO userCreateDTO);
}
