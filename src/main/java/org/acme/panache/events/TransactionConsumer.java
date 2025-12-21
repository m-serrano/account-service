package org.acme.panache.events;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import org.acme.panache.entity.Account;
import org.acme.panache.entity.AccountStatus;
import org.acme.panache.events.dto.TransactionEvent;
import org.acme.panache.events.dto.TransactionResultEvent;
import org.acme.panache.service.AccountService;
import org.acme.panache.service.CustomerService;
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
      this.validateAccountNumbers(event);
      var sourceAccountOptional = this.accountService.getAccountByNumber(event.sourceAccountNumber);
      var targetAccountOptional = this.accountService.getAccountByNumber(event.targetAccountNumber);
      if (sourceAccountOptional.isPresent()
          && targetAccountOptional.isPresent()
      ) {
        var sourceAccount = sourceAccountOptional.get();
        var targetAccount = targetAccountOptional.get();
        this.validateTransactionAmount(event, sourceAccount);

        this.validateClient(sourceAccount);
        this.validateClient(targetAccount);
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

  private void validateClient(Account account) {
    if (!this.customerService.isCustomerValid(account.customerId)) {
      throw new IllegalStateException("Invalid customer");
    }
  }

  private void validateAccountNumbers(TransactionEvent event) {
    if (event.sourceAccountNumber.equalsIgnoreCase(event.targetAccountNumber)) {
      throw new IllegalStateException("Target account number must be different from origin account");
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