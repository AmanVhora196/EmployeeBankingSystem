package com.ebms.controller;

import com.ebms.repository.CreditCardRepository;
import com.ebms.service.CreditCardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cards")
public class CreditCardController {
    private final CreditCardRepository repo;
    private final CreditCardService service;

    public CreditCardController(CreditCardRepository repo, CreditCardService service) {
        this.repo = repo;
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("cards", repo.findAll());
        return "cards";
    }

    @PostMapping("/apply")
    public String apply(@RequestParam Long customerId, @RequestParam String cardNumber) {
        service.apply(customerId, cardNumber);
        return "redirect:/cards";
    }

    @GetMapping("/{id}/lock")
    public String lock(@PathVariable Long id) {
        service.lock(id);
        return "redirect:/cards";
    }

    @PostMapping("/{id}/replace")
    public String replace(@PathVariable Long id, @RequestParam String newCardNumber) {
        service.replace(id, newCardNumber);
        return "redirect:/cards";
    }
}
