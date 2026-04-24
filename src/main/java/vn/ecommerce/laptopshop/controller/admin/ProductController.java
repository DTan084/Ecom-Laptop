package vn.ecommerce.laptopshop.controller.admin;

import java.util.List;
import java.util.Optional;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import vn.ecommerce.laptopshop.domain.Product;
import vn.ecommerce.laptopshop.domain.constant.PaginationConstants;
import vn.ecommerce.laptopshop.domain.dto.ProductDTO;
import vn.ecommerce.laptopshop.domain.dto.ProductReadDTO;
import vn.ecommerce.laptopshop.exception.ResourceNotFoundException;
import vn.ecommerce.laptopshop.mapper.ProductMapper;
import vn.ecommerce.laptopshop.service.IProductService;
import vn.ecommerce.laptopshop.service.UploadService;
import vn.ecommerce.laptopshop.util.PaginationUtils;

@Controller
@Secured("ROLE_ADMIN")
public class ProductController {

    private final UploadService uploadService;
    private final IProductService productService;
    private final ProductMapper productMapper;

    public ProductController(
            UploadService uploadService,
            IProductService productService,
            ProductMapper productMapper) {
        this.uploadService = uploadService;
        this.productService = productService;
        this.productMapper = productMapper;
    }

    @GetMapping("/admin/product")
    public String getProduct(
            Model model,
            @RequestParam(value = "page", required = false) String pageParam) {
        int page = PaginationUtils.parsePage(pageParam);

        Pageable pageable = PageRequest.of(page - 1, PaginationConstants.ADMIN_PAGE_SIZE);
        Page<Product> prs = this.productService.fetchProducts(pageable);
        List<ProductReadDTO> listProducts = this.productMapper.toReadDTOList(prs.getContent());

        model.addAttribute("products", listProducts);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", prs.getTotalPages());

        return "admin/product/show";
    }

    @GetMapping("/admin/product/create")
    public String getCreateProductPage(Model model) {
        model.addAttribute("newProduct", new ProductDTO());
        return "admin/product/create";
    }

    @PostMapping("/admin/product/create")
    public String handleCreateProduct(
            @ModelAttribute("newProduct") @Valid ProductDTO productDTO,
            BindingResult newProductBindingResult,
            @RequestParam("imageFile") MultipartFile file) {
        if (newProductBindingResult.hasErrors()) {
            return "admin/product/create";
        }

        String image = this.uploadService.handleSaveUploadFile(file, "product");
        productDTO.setImage(image);
        this.productService.createProduct(this.productMapper.toEntity(productDTO));

        return "redirect:/admin/product";
    }

    @GetMapping("/admin/product/update/{id}")
    public String getUpdateProductPage(Model model, @PathVariable long id) {
        Product currentProduct = this.productService.fetchProductById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id = " + id));
        model.addAttribute("newProduct", this.productMapper.toDTO(currentProduct));
        return "admin/product/update";
    }

    @PostMapping("/admin/product/update")
    public String handleUpdateProduct(
            @ModelAttribute("newProduct") @Valid ProductDTO productDTO,
            BindingResult newProductBindingResult,
            @RequestParam("imageFile") MultipartFile file) {
        if (newProductBindingResult.hasErrors()) {
            return "admin/product/update";
        }

        Product currentProduct = this.productService.fetchProductById(productDTO.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id = " + productDTO.getId()));

        if (!file.isEmpty()) {
            currentProduct.setImage(this.uploadService.handleSaveUploadFile(file, "product"));
        }

        this.productMapper.applyUpdate(currentProduct, productDTO);
        this.productService.createProduct(currentProduct);

        return "redirect:/admin/product";
    }

    @GetMapping("/admin/product/delete/{id}")
    public String getDeleteProductPage(Model model, @PathVariable long id) {
        model.addAttribute("id", id);
        model.addAttribute("newProduct", new ProductDTO());
        return "admin/product/delete";
    }

    @PostMapping("/admin/product/delete")
    public String postDeleteProduct(@ModelAttribute("newProduct") ProductDTO productDTO) {
        this.productService.deleteProduct(productDTO.getId());
        return "redirect:/admin/product";
    }

    @GetMapping("/admin/product/{id}")
    public String getProductDetailPage(Model model, @PathVariable long id) {
        ProductReadDTO product = this.productMapper.toReadDTO(
                this.productService.fetchProductById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id = " + id)));
        model.addAttribute("product", product);
        model.addAttribute("id", id);
        return "admin/product/detail";
    }
}
