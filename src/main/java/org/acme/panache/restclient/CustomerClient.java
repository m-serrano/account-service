package org.acme.panache.restclient;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.acme.panache.dto.CustomerDto;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import io.smallrye.mutiny.Uni;

@RegisterRestClient(configKey = "customer-api")
@Path("/customers")
public interface CustomerClient {

  @GET
  @Path("/{id}")
  Uni<CustomerDto> getCustomerById(@PathParam("id") Long id);
}