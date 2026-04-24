package vn.ecommerce.laptopshop.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import vn.ecommerce.laptopshop.domain.Cart;
import vn.ecommerce.laptopshop.domain.Product;
import vn.ecommerce.laptopshop.domain.Role;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.repository.CartRepository;
import vn.ecommerce.laptopshop.repository.ProductRepository;
import vn.ecommerce.laptopshop.repository.RoleRepository;
import vn.ecommerce.laptopshop.repository.UserRepository;

@Component
@ConditionalOnProperty(prefix = "app.data.init", name = "enabled", havingValue = "true")
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.data.init.admin-email:admin@laptopshop.vn}")
    private String adminEmail;

    @Value("${app.data.init.admin-password:123456}")
    private String adminPassword;

    @Value("${app.data.init.admin-full-name:System Admin}")
    private String adminFullName;

    @Value("${app.data.init.demo-user-email:user@laptopshop.vn}")
    private String demoUserEmail;

    @Value("${app.data.init.demo-user-password:123456}")
    private String demoUserPassword;

    @Value("${app.data.init.demo-user-full-name:Demo User}")
    private String demoUserFullName;

    public DataInitializer(
            RoleRepository roleRepository,
            UserRepository userRepository,
            CartRepository cartRepository,
            ProductRepository productRepository,
            PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        Role adminRole = ensureRole("ADMIN", "Administrator role");
        Role userRole = ensureRole("USER", "Default user role");

        if (!userRepository.existsByEmail(adminEmail)) {
            User admin = new User();
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setFullName(adminFullName);
            admin.setRole(adminRole);
            userRepository.save(admin);
        }

        if (!userRepository.existsByEmail(demoUserEmail)) {
            User demoUser = new User();
            demoUser.setEmail(demoUserEmail);
            demoUser.setPassword(passwordEncoder.encode(demoUserPassword));
            demoUser.setFullName(demoUserFullName);
            demoUser.setRole(userRole);
            User savedDemoUser = userRepository.save(demoUser);
            ensureCart(savedDemoUser);
        } else {
            User existingDemoUser = userRepository.findByEmail(demoUserEmail);
            ensureCart(existingDemoUser);
        }

        seedProductsIfEmpty();
    }

    private Role ensureRole(String name, String description) {
        Role role = roleRepository.findByName(name);
        if (role == null) {
            role = new Role();
            role.setName(name);
            role.setDescription(description);
            return roleRepository.save(role);
        }
        return role;
    }

        private void seedProductsIfEmpty() {
        if (productRepository.count() > 0) {
            return;
        }

        productRepository.save(buildProduct(
            "MacBook Air M2 13 inch",
            25990000,
            "1711079954090-apple-01.png",
            "Laptop mong nhe cho cong viec van phong va hoc tap.",
            "MacBook Air M2, 8GB RAM, SSD 256GB",
            20,
            "APPLE",
            "MONG-NHE"));

        productRepository.save(buildProduct(
            "Dell XPS 13",
            31990000,
            "1711078452562-dell-01.png",
            "Ultrabook cao cap, man hinh dep, hieu nang on dinh.",
            "Dell XPS 13, Intel Core i7, SSD 512GB",
            15,
            "DELL",
            "DOANH-NHAN"));

        productRepository.save(buildProduct(
            "ASUS ROG Strix G16",
            35990000,
            "1711081080930-asus-03.png",
            "Laptop gaming manh me, phu hop cho game va do hoa.",
            "ROG Strix G16, RTX 4060, RAM 16GB",
            18,
            "ASUS",
            "GAMING"));

        productRepository.save(buildProduct(
            "Lenovo IdeaPad 5",
            16990000,
            "1711079073759-lenovo-01.png",
            "Laptop can bang gia thanh va hieu nang cho sinh vien.",
            "IdeaPad 5, Ryzen 5, RAM 16GB",
            30,
            "LENOVO",
            "SINHVIEN-VANPHONG"));

        productRepository.save(buildProduct(
            "Acer Aspire 7",
            19990000,
            "1711080948771-acer-01.png",
            "Laptop tam trung cho hoc tap, lap trinh va giai tri.",
            "Aspire 7, Core i5, RTX 3050",
            25,
            "ACER",
            "SINHVIEN-VANPHONG"));

        productRepository.save(buildProduct(
            "LG Gram 14",
            28990000,
            "1711080386941-lg-01.png",
            "Laptop cuc ky nhe, pin tot, phu hop di chuyen nhieu.",
            "LG Gram 14, Intel Core i7, RAM 16GB",
            12,
            "LG",
            "MONG-NHE"));

        productRepository.save(buildProduct(
            "MacBook Pro 14",
            42990000,
            "1711080787179-apple-02.png",
            "Laptop cao cap danh cho cong viec sang tao noi dung.",
            "MacBook Pro 14, M3 Pro, RAM 18GB",
            10,
            "APPLE",
            "THIET-KE-DO-HOA"));

        productRepository.save(buildProduct(
            "ASUS Zenbook 14",
            24990000,
            "1711078092373-asus-01.png",
            "Laptop gon nhe, phu hop sinh vien va nhan vien van phong.",
            "Zenbook 14, Core Ultra 5, RAM 16GB",
            14,
            "ASUS",
            "MONG-NHE"));

        productRepository.save(buildProduct(
            "ASUS TUF Gaming A15",
            27990000,
            "1711079496409-asus-02.png",
            "Laptop gaming can bang hieu nang va gia thanh.",
            "TUF A15, Ryzen 7, RTX 4050",
            16,
            "ASUS",
            "GAMING"));

        productRepository.save(buildProduct(
            "Dell Inspiron 15",
            18990000,
            "1711081278418-dell-02.png",
            "Laptop pho thong cho hoc tap, lam viec va giai tri.",
            "Inspiron 15, Core i5, RAM 16GB",
            22,
            "DELL",
            "SINHVIEN-VANPHONG"));
        }

    private void ensureCart(User user) {
        if (user == null) {
            return;
        }
        if (cartRepository.findByUser(user) == null) {
            Cart cart = new Cart();
            cart.setUser(user);
            cart.setSum(0);
            cartRepository.save(cart);
        }
    }

        private Product buildProduct(
            String name,
            double price,
            String image,
            String detailDesc,
            String shortDesc,
            long quantity,
            String factory,
            String target) {
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setImage(image);
        product.setDetailDesc(detailDesc);
        product.setShortDesc(shortDesc);
        product.setQuantity(quantity);
        product.setSold(0);
        product.setFactory(factory);
        product.setTarget(target);
        return product;
        }
}

