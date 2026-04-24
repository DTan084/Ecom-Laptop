package vn.ecommerce.laptopshop.controller.admin;

import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.constant.PaginationConstants;
import vn.ecommerce.laptopshop.domain.dto.UserCreateDTO;
import vn.ecommerce.laptopshop.domain.dto.UserDeleteDTO;
import vn.ecommerce.laptopshop.domain.dto.UserReadDTO;
import vn.ecommerce.laptopshop.domain.dto.UserUpdateDTO;
import vn.ecommerce.laptopshop.exception.ResourceNotFoundException;
import vn.ecommerce.laptopshop.mapper.UserMapper;
import vn.ecommerce.laptopshop.service.IUserRegistrationService;
import vn.ecommerce.laptopshop.service.IUserService;
import vn.ecommerce.laptopshop.service.UploadService;
import vn.ecommerce.laptopshop.util.PaginationUtils;

@Controller
@Secured("ROLE_ADMIN")
public class UserController {

    private final IUserService userService;
    private final UploadService uploadService;
    private final IUserRegistrationService userRegistrationService;
    private final UserMapper userMapper;

    public UserController(
            UploadService uploadService,
            IUserService userService,
            IUserRegistrationService userRegistrationService,
            UserMapper userMapper) {
        this.userService = userService;
        this.uploadService = uploadService;
        this.userRegistrationService = userRegistrationService;
        this.userMapper = userMapper;
    }

    @RequestMapping("/admin/user")
    public String getUserPage(Model model,
            @RequestParam(value = "page", required = false) String pageParam) {
        int page = PaginationUtils.parsePage(pageParam);

        Pageable pageable = PageRequest.of(page - 1, PaginationConstants.ADMIN_USER_PAGE_SIZE);
        Page<User> usersPage = this.userService.getAllUsers(pageable);
        model.addAttribute("users", usersPage.getContent().stream()
            .map(this.userMapper::toReadDTO)
            .collect(Collectors.toList()));

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", usersPage.getTotalPages());
        return "admin/user/show";
    }

    @RequestMapping("/admin/user/{id}")
    public String getUserDetailPage(Model model, @PathVariable long id) {
        User user = this.userService.getUserById(id);
        if (user == null) {
            throw new ResourceNotFoundException("User với id = " + id + " không tồn tại");
        }
        UserReadDTO userReadDTO = this.userMapper.toReadDTO(user);
        model.addAttribute("user", userReadDTO);
        model.addAttribute("id", id);
        return "admin/user/detail";
    }

    @GetMapping("/admin/user/create") // GET
    public String getCreateUserPage(Model model) {
        model.addAttribute("newUser", new UserCreateDTO());
        return "admin/user/create";
    }

    @PostMapping(value = "/admin/user/create")
    public String createUserPage(Model model,
            @ModelAttribute("newUser") @Valid UserCreateDTO newUser,
            BindingResult newUserBindingResult,
            @RequestParam("imageFile") MultipartFile file) {

        // List<FieldError> errors = newUserBindingResult.getFieldErrors();
        // for (FieldError error : errors) {
        // System.out.println(">>>>" + error.getField() + " - " +
        // error.getDefaultMessage());
        // }

        // validate
        if (newUserBindingResult.hasErrors()) {
            return "admin/user/create";
        }

        //
        String avatar = this.uploadService.handleSaveUploadFile(file, "avatar");
        newUser.setAvatar(avatar);
        this.userRegistrationService.createAdminUser(newUser);
        return "redirect:/admin/user";
    }

    @RequestMapping("/admin/user/update/{id}") // GET
    public String getUpdateUserPage(Model model, @PathVariable long id) {
        User currentUser = this.userService.getUserById(id);
        if (currentUser == null) {
            throw new ResourceNotFoundException("User với id = " + id + " không tồn tại");
        }
        model.addAttribute("newUser", this.userMapper.toUpdateDTO(currentUser));
        model.addAttribute("user", this.userMapper.toReadDTO(currentUser));
        return "admin/user/update";
    }

    @PostMapping("/admin/user/update")
    public String postUpdateUser(Model model, @ModelAttribute("newUser") @Valid UserUpdateDTO newUser,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            User currentUser = this.userService.getUserById(newUser.getId());
            if (currentUser != null) {
                model.addAttribute("user", this.userMapper.toReadDTO(currentUser));
            }
            return "admin/user/update";
        }
        this.userService.updateUser(newUser);
        return "redirect:/admin/user";
    }

    @GetMapping("/admin/user/delete/{id}")
    public String getDeleteUserPage(Model model, @PathVariable long id) {
        model.addAttribute("id", id);
        UserDeleteDTO userDeleteDTO = new UserDeleteDTO();
        userDeleteDTO.setId(id);
        model.addAttribute("newUser", userDeleteDTO);
        return "admin/user/delete";
    }

    @PostMapping("/admin/user/delete")
    public String postDeleteUser(Model model, @ModelAttribute("newUser") UserDeleteDTO userToDelete) {
        this.userService.deleteAUser(userToDelete.getId());
        return "redirect:/admin/user";
    }
}

