package org.banking.account.service;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.banking.account.dto.CustomerDto;
import org.banking.account.dto.CustomerStatus;
import org.banking.account.restclient.CustomerClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class CustomerService {

  private final String jwtIssuer = "https://mserrano.corp.com/auth";

  @Inject
  @RestClient
  CustomerClient customerClient;

  /*public Uni<Boolean> isCustomerValid(String customerId) {
    return customerClient.getCustomerById(customerId)
        .onItem().transform(customer -> CustomerStatus.ACTIVE.equals(customer.status))
        .onFailure().recoverWithItem(false);
  }*/
  public Boolean isValidCustomer(String customerId, String sourceClientEmail) {
    CustomerDto customer = customerClient.getCustomerById(customerId, "Bearer " + createJwtToken(sourceClientEmail));
    return CustomerStatus.ACTIVE.equals(customer.status);
  }

  private String createJwtToken(String sourceClientEmail){
    return    Jwt.issuer(jwtIssuer)
        .upn(sourceClientEmail)
        .expiresIn(3600)
        .sign();
  }
}
