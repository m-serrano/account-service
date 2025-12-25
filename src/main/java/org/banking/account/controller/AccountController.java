package org.banking.account.controller;

import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.banking.account.entity.Account;
import org.banking.account.service.AccountService;

import java.util.List;
import java.util.Optional;

@Path("/account")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AccountController {

  @Inject
  AccountService service;

  @GET
  @Path("{number}")
  @Authenticated
  public Account getSingle(@PathParam("number") String accountNumber) {
    Optional<Account> entity = service.getAccountByNumber(accountNumber);
    if (entity.isEmpty()) {
      throw new WebApplicationException("Account with number of " + accountNumber + " does not exist.", 404);
    }
    return entity.get();
  }

  @GET
  @Path("customer/{id}")
  @Authenticated
  public List<Account> getByCustomerId(@PathParam("id") String customerId) {
    List<Account> entities = service.getAccountByCustomerId(customerId);
    if (entities.isEmpty()) {
      throw new WebApplicationException("Customer has no accounts.", 404);
    }
    return entities;
  }
}