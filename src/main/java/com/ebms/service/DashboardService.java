package com.ebms.service;

import com.ebms.repository.*;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
    private final CustomerRepository customerRepo;
    private final AccountRepository accountRepo;
    private final LoanRepository loanRepo;
    private final FraudReportRepository fraudRepo;

    public DashboardService(CustomerRepository customerRepo, AccountRepository accountRepo, LoanRepository loanRepo, FraudReportRepository fraudRepo) {
        this.customerRepo = customerRepo;
        this.accountRepo = accountRepo;
        this.loanRepo = loanRepo;
        this.fraudRepo = fraudRepo;
    }

    public long totalCustomers() { return customerRepo.count(); }
    public long totalAccounts()   { return accountRepo.count(); }
    public long totalLoans()      { return loanRepo.count(); }
    public long openFrauds()      { return fraudRepo.findAll().stream().filter(f -> "OPEN".equalsIgnoreCase(f.getStatus())).count(); }
}
