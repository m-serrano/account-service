package org.acme.panache.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.acme.panache.entity.Account;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class AccountRepository implements PanacheRepository<Account> {

  // RF2: Obtener cuenta por número
  public Optional<Account> findByAccountNumber(String accountNumber) {
    return find("accountNumber", accountNumber).firstResultOptional();
  }

  // RF2: Listar cuentas de un cliente
  public List<Account> findByCustomerId(String customerId) {
    return list("customerId", customerId);
  }
}