package vn.ecommerce.laptopshop.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.access.annotation.Secured;

import vn.ecommerce.laptopshop.service.IDashboardService;

@Controller
@Secured("ROLE_ADMIN")
public class DashboardController {

    private final IDashboardService dashboardService;

    public DashboardController(IDashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/admin")
    public String getDashboard(Model model) {
        model.addAttribute("countUsers", this.dashboardService.countUsers());
        model.addAttribute("countProducts", this.dashboardService.countProducts());
        model.addAttribute("countOrders", this.dashboardService.countOrders());
        return "admin/dashboard/show";
    }
}

