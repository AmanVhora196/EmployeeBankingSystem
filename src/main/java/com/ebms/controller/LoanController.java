package com.ebms.controller;

import com.ebms.repository.LoanRepository;
import com.ebms.service.LoanService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/loans")
public class LoanController {
    private final LoanRepository repo;
    private final LoanService service;

    public LoanController(LoanRepository repo, LoanService service) {
        this.repo = repo;
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("loans", repo.findAll());
        return "loans";
    }

    @PostMapping("/apply")
    public String apply(@RequestParam Long customerId, @RequestParam BigDecimal amount) {
        service.applyLoan(customerId, amount);
        return "redirect:/loans";
    }

    @PostMapping("/{id}/status")
    public String setStatus(@PathVariable Long id, @RequestParam String status) {
        service.setStatus(id, status);
        return "redirect:/loans";
    }
}
