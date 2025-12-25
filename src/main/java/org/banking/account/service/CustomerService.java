package org.banking.account.service;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.banking.account.restclient.CustomerClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class CustomerService {

  private static final long EXPIRES_IN = 60;
  private final String JWT_ISSUER = "https://mserrano.corp.com/auth";

  @Inject
  @RestClient
  CustomerClient customerClient;

  public Boolean isValidCustomer(String customerId, String sourceClientEmail) {
    var customer = customerClient.getCustomerById(customerId, "Bearer " + createJwtToken(sourceClientEmail));
    return customer.isActive();
  }

  private String createJwtToken(String sourceClientEmail) {
    return Jwt.issuer(JWT_ISSUER)
        .upn(sourceClientEmail)
        .expiresIn(EXPIRES_IN)
        .sign();
  }
}
