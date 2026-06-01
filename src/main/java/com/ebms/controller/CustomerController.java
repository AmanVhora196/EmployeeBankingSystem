package com.ebms.controller;

import com.ebms.model.Customer;
import com.ebms.repository.CustomerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("customers", repo.findAll());
        model.addAttribute("customer", new Customer());
        return "customers";
    }

    @PostMapping
    public String create(@ModelAttribute Customer customer) {
        repo.save(customer);
        return "redirect:/customers";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/customers";
    }
}
