package com.ebms.service;

import com.ebms.model.CreditCard;
import com.ebms.model.Customer;
import com.ebms.repository.CreditCardRepository;
import com.ebms.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreditCardService {
    private final CreditCardRepository cardRepo;
    private final CustomerRepository customerRepo;

    public CreditCardService(CreditCardRepository cardRepo, CustomerRepository customerRepo) {
        this.cardRepo = cardRepo;
        this.customerRepo = customerRepo;
    }

    @Transactional
    public CreditCard apply(Long customerId, String cardNumber) {
        Customer c = customerRepo.findById(customerId).orElseThrow();
        CreditCard cc = new CreditCard();
        cc.setCustomer(c);
        cc.setCardNumber(cardNumber);
        cc.setStatus("ACTIVE");
        return cardRepo.save(cc);
    }

    @Transactional
    public CreditCard lock(Long cardId) {
        CreditCard cc = cardRepo.findById(cardId).orElseThrow();
        cc.setStatus("LOCKED");
        return cardRepo.save(cc);
    }

    @Transactional
    public CreditCard replace(Long cardId, String newCardNumber) {
        CreditCard cc = cardRepo.findById(cardId).orElseThrow();
        cc.setCardNumber(newCardNumber);
        cc.setStatus("REPLACED");
        return cardRepo.save(cc);
    }
}
