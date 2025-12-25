package org.banking.account.dto;

import java.math.BigDecimal;

public record TransactionInitiatedEventDto(String transactionId,
                                           String sourceEmail,
                                           String sourceAccountNumber,
                                           String targetAccountNumber,
                                           BigDecimal amount) {
}
