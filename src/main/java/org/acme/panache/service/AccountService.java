package org.acme.panache.service;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.panache.restclient.CustomerClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class AccountService {

  @Inject
  @RestClient
  CustomerClient customerClient;

  public Uni<Boolean> isCustomerValid(Long customerId) {
    return customerClient.getCustomerById(customerId)
        .onItem().transform(customer -> "ACTIVE".equals(customer.status))
        .onFailure().recoverWithItem(false);
  }
}
