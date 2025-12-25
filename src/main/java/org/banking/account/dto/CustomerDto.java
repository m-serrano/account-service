package org.banking.account.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true) // Ignora campos que no necesitemos
public class CustomerDto {

  public Long id;
  public String name;
  public String document;
  public String email;
  public CustomerStatus status;

  // Constructor vacío requerido para la deserialización de JSON
  public CustomerDto() {}

  // Constructor de conveniencia
  public CustomerDto(Long id, CustomerStatus status) {
    this.id = id;
    this.status = status;
  }

  // Método de utilidad para la lógica de negocio
  public boolean isActive() {
    return CustomerStatus.ACTIVE.equals(this.status);
  }
}
