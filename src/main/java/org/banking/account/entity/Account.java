package org.banking.account.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class Account {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long id;

  @Column(unique = true, nullable = false)
  @NotBlank(message = "El número de cuenta es obligatorio")
  public String accountNumber;

  @Column(nullable = false)
  public String customerId;

  @DecimalMin(value = "0.0", message = "El saldo no puede ser negativo")
  public BigDecimal balance;

  @Enumerated(EnumType.STRING)
  public AccountType type; // CHECKING, SAVINGS

  @Enumerated(EnumType.STRING)
  public AccountStatus status; // ACTIVE, INACTIVE, FROZEN
}