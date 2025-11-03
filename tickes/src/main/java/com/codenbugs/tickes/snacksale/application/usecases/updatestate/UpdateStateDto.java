package com.codenbugs.tickes.snacksale.application.usecases.updatestate;

import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import lombok.Value;

import java.util.UUID;

@Value
public class UpdateStateDto {
    UUID id;
    SnackSaleStatus status;
}
