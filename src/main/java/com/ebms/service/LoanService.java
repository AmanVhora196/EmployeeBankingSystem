package com.ebms.service;

import com.ebms.model.Customer;
import com.ebms.model.Loan;
import com.ebms.repository.CustomerRepository;
import com.ebms.repository.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class LoanService {
    private final LoanRepository loanRepo;
    private final CustomerRepository customerRepo;

    public LoanService(LoanRepository loanRepo, CustomerRepository customerRepo) {
        this.loanRepo = loanRepo;
        this.customerRepo = customerRepo;
    }

    @Transactional
    public Loan applyLoan(Long customerId, BigDecimal amount) {
        Customer c = customerRepo.findById(customerId).orElseThrow();
        Loan l = new Loan();
        l.setCustomer(c);
        l.setAmount(amount);
        l.setStatus("APPLIED");
        return loanRepo.save(l);
    }

    @Transactional
    public Loan setStatus(Long loanId, String status) {
        Loan l = loanRepo.findById(loanId).orElseThrow();
        l.setStatus(status);
        return loanRepo.save(l);
    }
}
