package org.banking.account.dto;

public record TransactionResultEventDto(String transactionId,
                                        boolean success) {
}
