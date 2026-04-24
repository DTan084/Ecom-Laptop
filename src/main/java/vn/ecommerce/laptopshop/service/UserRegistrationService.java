package vn.ecommerce.laptopshop.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.constant.RoleConstants;
import vn.ecommerce.laptopshop.domain.dto.RegisterDTO;
import vn.ecommerce.laptopshop.domain.dto.UserCreateDTO;
import vn.ecommerce.laptopshop.mapper.UserMapper;

@Service
public class UserRegistrationService implements IUserRegistrationService {
    private final IUserService userService;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserRegistrationService(IUserService userService, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    @Override
    public User registerCustomer(RegisterDTO registerDTO) {
        User user = this.userService.registerDTOtoUser(registerDTO);
        user.setPassword(this.passwordEncoder.encode(user.getPassword()));
        user.setRole(this.userService.getRoleByName(RoleConstants.USER));
        return this.userService.handleSaveUser(user);
    }

    @Override
    public User createAdminUser(UserCreateDTO userCreateDTO) {
        User user = this.userMapper.toEntity(userCreateDTO);
        user.setPassword(this.passwordEncoder.encode(userCreateDTO.getPassword()));
        user.setRole(this.userService.getRoleByName(userCreateDTO.getRoleName()));
        return this.userService.handleSaveUser(user);
    }
}
