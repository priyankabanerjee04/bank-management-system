package com.bank.bank_management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bank.bank_management.model.Account;
import com.bank.bank_management.repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    public Account createAccount(Account account) {
        if (account.getBalance() < 500) {
            throw new RuntimeException("Minimum initial deposit of 500 is required to open an account!");
        }
        return accountRepository.save(account);
    }

    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + id));
    }

    public Account deposit(Long id, double amount) {
        Account account = getAccount(id);
        if (amount <= 0) {
            throw new RuntimeException("Deposit amount must be greater than 0!");
        }
        double newBalance = account.getBalance() + amount;
        account.setBalance(newBalance);
        return accountRepository.save(account);
    }

    public Account withdraw(Long id, double amount) {
        Account account = getAccount(id);
        if (amount <= 0) {
            throw new RuntimeException("Withdrawal amount must be greater than 0!");
        }
        if ((account.getBalance() - amount) < 500) {
            throw new RuntimeException("Insufficient balance! A minimum balance of 500 must be maintained.");
        }
        double newBalance = account.getBalance() - amount;
        account.setBalance(newBalance);
        return accountRepository.save(account);
    }
}