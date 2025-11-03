package com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto;

import lombok.Value;

import java.util.UUID;

@Value
public class RetryPaymentRequestDto {
    UUID walletId;
}
