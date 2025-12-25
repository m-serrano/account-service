package org.banking.account.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.banking.account.entity.Account;
import org.banking.account.repository.AccountRepository;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class AccountService {

  @Inject
  AccountRepository repository;

  public Optional<Account> getAccountByNumber(String accountNumber){
    return this.repository.findByAccountNumber(accountNumber);
  }

  public List<Account> getAccountByCustomerId(String customerId){
    return this.repository.findByCustomerId(customerId);
  }
}
