package org.banking.account.events;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import org.banking.account.entity.Account;
import org.banking.account.entity.AccountStatus;
import org.banking.account.events.dto.TransactionEvent;
import org.banking.account.events.dto.TransactionResultEvent;
import org.banking.account.service.AccountService;
import org.banking.account.service.CustomerService;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.math.BigDecimal;

@ApplicationScoped
public class TransactionConsumer {

  @Inject
  AccountService accountService;

  @Inject
  CustomerService customerService;

  @Inject
  @Channel("transaction-result")
  Emitter<TransactionResultEvent> eventEmitter;

  @Incoming("transaction-initiated")
  @Transactional
  public void processTransaction(TransactionEvent event) {
    boolean successfullResult = true;
    try {
      var sourceAccountOptional = this.accountService.getAccountByNumber(event.sourceAccountNumber);
      var targetAccountOptional = this.accountService.getAccountByNumber(event.targetAccountNumber);
      if (sourceAccountOptional.isPresent()
          && targetAccountOptional.isPresent()
      ) {
        var sourceAccount = sourceAccountOptional.get();
        var targetAccount = targetAccountOptional.get();
        this.validateTransactionAmount(event, sourceAccount);

        this.validateAccountCustomer(sourceAccount, event.sourceEmail);
        this.validateAccountCustomer(targetAccount, event.sourceEmail);
        this.validateAccountStatus(sourceAccount);
        this.validateAccountStatus(targetAccount);
        sourceAccount.balance = sourceAccount.balance.subtract(event.amount);
        targetAccount.balance = targetAccount.balance.add(event.amount);
      }
    } catch (Exception e) {
      successfullResult = false;
    }
    eventEmitter.send(new TransactionResultEvent(event.transactionId, successfullResult));
  }

  private void validateAccountCustomer(Account account, String sourceClientEmail) {
    if (!this.customerService.isValidCustomer(account.customerId, sourceClientEmail)) {
      throw new IllegalStateException("Invalid account's customer");
    }
  }

  private void validateTransactionAmount(TransactionEvent event, Account sourceAccount) {
    if (event.amount.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalStateException("Invalid transaction amount");
    }
    if(sourceAccount.balance.compareTo(event.amount) < 0){
      throw new IllegalStateException("Insufficient balance");
    }
  }

  private void validateAccountStatus(Account account) {
    if (account.status != AccountStatus.ACTIVE) {
      throw new IllegalStateException("Invalid account status");
    }
  }
}