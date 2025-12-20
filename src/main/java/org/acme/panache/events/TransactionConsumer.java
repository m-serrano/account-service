package org.acme.panache.events;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.acme.panache.events.dto.TransactionEvent;
import org.acme.panache.events.dto.TransactionResultEvent;
import org.acme.panache.repository.AccountRepository;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class TransactionConsumer {

  @Inject
  AccountRepository repository;

  @Inject
  @Channel("transaction-result")
  Emitter<TransactionResultEvent> eventEmitter;

  @Incoming("transaction-initiated")
  @Transactional
  public void processTransaction(TransactionEvent event) {
    // 1. Deserializar mensaje (usando un DTO de transacción)
    // 2. Buscar cuenta origen y destino
    var sourceAccount = repository.findByAccountNumber(event.sourceAccountNumber);
    var targetAccountNumber = repository.findByAccountNumber(event.targetAccountNumber);
    // 3. Aplicar débitos/créditos:
    //    accountOrigin.balance = accountOrigin.balance.subtract(amount);
    //    accountDest.balance = accountDest.balance.add(amount);
    // 4. Los cambios se guardan automáticamente por el contexto transaccional

    // Publicamos evento a Kafka para Transaction Service
    eventEmitter.send(new TransactionResultEvent(event.transactionId, true));
  }

  /*@Incoming("transaction-initiated")
  @Transactional
  public void processTransaction(String message) {
    // 1. Deserializar mensaje (usando un DTO de transacción)
    // 2. Buscar cuenta origen y destino
    // 3. Aplicar débitos/créditos:
    //    accountOrigin.balance = accountOrigin.balance.subtract(amount);
    //    accountDest.balance = accountDest.balance.add(amount);
    // 4. Los cambios se guardan automáticamente por el contexto transaccional
  }*/
}