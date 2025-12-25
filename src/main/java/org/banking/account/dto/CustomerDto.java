package org.banking.account.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CustomerDto(Long id,
                          String name,
                          String document,
                          String email,
                          CustomerStatus status) {
  public boolean isActive() {
    return CustomerStatus.ACTIVE.equals(this.status());
  }
}
