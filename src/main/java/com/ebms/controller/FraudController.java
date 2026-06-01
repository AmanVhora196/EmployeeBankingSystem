package com.ebms.controller;

import com.ebms.repository.FraudReportRepository;
import com.ebms.service.FraudService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/fraud")
public class FraudController {

    private final FraudReportRepository repo;
    private final FraudService service;

    public FraudController(FraudReportRepository repo, FraudService service) {
        this.repo = repo;
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("reports", repo.findAll());
        return "fraud";
    }

    @PostMapping("/report")
    public String report(@RequestParam Long customerId, @RequestParam String cardNumber, @RequestParam String description) {
        service.report(customerId, cardNumber, description);
        return "redirect:/fraud";
    }

    @GetMapping("/{id}/resolve")
    public String resolve(@PathVariable Long id) {
        service.resolve(id);
        return "redirect:/fraud";
    }
}
