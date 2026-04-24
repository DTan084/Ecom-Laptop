package vn.ecommerce.laptopshop.service;

import java.util.List;
import java.util.Objects;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import vn.ecommerce.laptopshop.domain.Role;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.dto.RegisterDTO;
import vn.ecommerce.laptopshop.domain.dto.UserUpdateDTO;
import vn.ecommerce.laptopshop.exception.ResourceNotFoundException;
import vn.ecommerce.laptopshop.mapper.UserMapper;
import vn.ecommerce.laptopshop.repository.RoleRepository;
import vn.ecommerce.laptopshop.repository.UserRepository;

@Service
public class UserService implements IUserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository,
            RoleRepository roleRepository,
            UserMapper userMapper) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userMapper = userMapper;
    }

    @Override
    public Page<User> getAllUsers(Pageable page) {
        return this.userRepository.findAll(Objects.requireNonNull(page));
    }

    @Override
    public List<User> getAllUsersByEmail(String email) {
        return this.userRepository.findOneByEmail(email);
    }

    @Override
    @Transactional
    public User handleSaveUser(User user) {
        return this.userRepository.save(user);
    }

    @Override
    public User getUserById(long id) {
        return this.userRepository.findById(id);
    }

    @Override
    public User fetchUserById(long id) {
        return this.userRepository.findById(id);
    }

    @Override
    @Transactional
    public User updateUser(UserUpdateDTO userUpdateDTO) {
        User currentUser = this.userRepository.findById(userUpdateDTO.getId());
        if (currentUser == null) {
            throw new ResourceNotFoundException("User với id = " + userUpdateDTO.getId() + " không tồn tại");
        }
        this.userMapper.applyUpdate(currentUser, userUpdateDTO);
        return this.userRepository.save(currentUser);
    }

    @Override
    @Transactional
    public void deleteAUser(long id) {
        this.userRepository.deleteById(id);
    }

    @Override
    public Role getRoleByName(String name) {
        return this.roleRepository.findByName(name);
    }

    @Override
    public User registerDTOtoUser(RegisterDTO registerDTO) {
        User user = new User();
        user.setFullName(registerDTO.getFirstName() + " " + registerDTO.getLastName());
        user.setEmail(registerDTO.getEmail());
        user.setPassword(registerDTO.getPassword());
        return user;
    }

    @Override
    public boolean checkEmailExist(String email) {
        return this.userRepository.existsByEmail(email);
    }

    @Override
    public User getUserByEmail(String email) {
        return this.userRepository.findByEmail(email);
    }

}

