package org.banking.account.events.dto;

import jakarta.validation.constraints.Email;

import java.math.BigDecimal;

public class TransactionEvent {
  public String transactionId; // ID único requerido por RF3
  public String sourceEmail;
  public String sourceAccountNumber;
  public String targetAccountNumber;
  public BigDecimal amount;

  public TransactionEvent(){}

  public TransactionEvent(String transactionId, String sourceAccountNumber, String targetAccountNumber, BigDecimal amount) {
    this.transactionId = transactionId;
    this.sourceAccountNumber = sourceAccountNumber;
    this.targetAccountNumber = targetAccountNumber;
    this.amount = amount;
  }
}
