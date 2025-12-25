package org.banking.account.events.dto;

public class TransactionResultEvent {
  public String transactionId; // ID único requerido por RF3
  public boolean success;

  public TransactionResultEvent(String transactionId, boolean success) {
    this.transactionId = transactionId;
    this.success = success;
  }
}
