package com.ebms.service;

import com.ebms.model.Customer;
import com.ebms.model.FraudReport;
import com.ebms.repository.CustomerRepository;
import com.ebms.repository.FraudReportRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FraudService {
    private final FraudReportRepository fraudRepo;
    private final CustomerRepository customerRepo;

    public FraudService(FraudReportRepository fraudRepo, CustomerRepository customerRepo) {
        this.fraudRepo = fraudRepo;
        this.customerRepo = customerRepo;
    }

    @Transactional
    public FraudReport report(Long customerId, String cardNumber, String description) {
        Customer c = customerRepo.findById(customerId).orElseThrow();
        FraudReport fr = new FraudReport();
        fr.setCustomer(c);
        fr.setCardNumber(cardNumber);
        fr.setDescription(description);
        fr.setStatus("OPEN");
        return fraudRepo.save(fr);
    }

    @Transactional
    public FraudReport resolve(Long reportId) {
        FraudReport fr = fraudRepo.findById(reportId).orElseThrow();
        fr.setStatus("RESOLVED");
        return fraudRepo.save(fr);
    }
}
