package com.ebms.controller;

import com.ebms.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalCustomers", dashboardService.totalCustomers());
        model.addAttribute("totalAccounts", dashboardService.totalAccounts());
        model.addAttribute("totalLoans", dashboardService.totalLoans());
        model.addAttribute("openFrauds", dashboardService.openFrauds());
        return "dashboard";
    }
}
