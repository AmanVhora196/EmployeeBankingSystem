package com.ebms.controller;

import com.ebms.model.Account;
import com.ebms.repository.AccountRepository;
import com.ebms.service.AccountService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/accounts")
public class AccountController {

    private final AccountRepository repo;
    private final AccountService service;

    public AccountController(AccountRepository repo, AccountService service) {
        this.repo = repo;
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("accounts", repo.findAll());
        return "accounts";
    }

    @PostMapping("/open")
    public String open(@RequestParam Long customerId, @RequestParam String type) {
        service.openAccount(customerId, type);
        return "redirect:/accounts";
    }

    @PostMapping("/{id}/modify")
    public String modify(@PathVariable Long id, @RequestParam String type, @RequestParam boolean active) {
        service.modifyAccount(id, type, active);
        return "redirect:/accounts";
    }

    @GetMapping("/{id}/close")
    public String close(@PathVariable Long id) {
        service.closeAccount(id);
        return "redirect:/accounts";
    }
}
