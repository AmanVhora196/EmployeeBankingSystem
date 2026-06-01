package com.ebms.service;

import com.ebms.model.Account;
import com.ebms.model.Customer;
import com.ebms.repository.AccountRepository;
import com.ebms.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class AccountService {
    private final AccountRepository accountRepo;
    private final CustomerRepository customerRepo;

    public AccountService(AccountRepository accountRepo, CustomerRepository customerRepo) {
        this.accountRepo = accountRepo;
        this.customerRepo = customerRepo;
    }

    @Transactional
    public Account openAccount(Long customerId, String type) {
        Customer c = customerRepo.findById(customerId).orElseThrow();
        Account a = new Account();
        a.setCustomer(c);
        a.setType(type);
        a.setBalance(BigDecimal.ZERO);
        a.setActive(true);
        return accountRepo.save(a);
    }

    @Transactional
    public Account modifyAccount(Long accountId, String type, boolean active) {
        Account a = accountRepo.findById(accountId).orElseThrow();
        a.setType(type);
        a.setActive(active);
        return accountRepo.save(a);
    }

    @Transactional
    public void closeAccount(Long accountId) {
        Account a = accountRepo.findById(accountId).orElseThrow();
        // Natural comment: we soft-close for demo; real systems may move funds, archive, etc.
        a.setActive(false);
        accountRepo.save(a);
    }
}
