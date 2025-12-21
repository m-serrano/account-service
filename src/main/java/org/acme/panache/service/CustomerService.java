package org.acme.panache.service;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.panache.dto.CustomerDto;
import org.acme.panache.dto.CustomerStatus;
import org.acme.panache.restclient.CustomerClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class CustomerService {

  @Inject
  @RestClient
  CustomerClient customerClient;

  /*public Uni<Boolean> isCustomerValid(String customerId) {
    return customerClient.getCustomerById(customerId)
        .onItem().transform(customer -> CustomerStatus.ACTIVE.equals(customer.status))
        .onFailure().recoverWithItem(false);
  }*/
  public Boolean isCustomerValid(String customerId) {
    CustomerDto customer = customerClient.getCustomerById(customerId);
    return CustomerStatus.ACTIVE.equals(customer.status);
  }
}
