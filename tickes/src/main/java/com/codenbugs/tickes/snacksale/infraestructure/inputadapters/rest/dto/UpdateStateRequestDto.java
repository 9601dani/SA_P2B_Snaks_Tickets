package com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto;

import com.codenbugs.tickes.snacksale.application.usecases.updatestate.UpdateStateDto;
import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Value;

import java.util.UUID;
@Value
public class UpdateStateRequestDto {
    @NotBlank
    UUID id;
    @NotBlank
    String status;

    public UpdateStateDto toApplicationDto() {
        return new UpdateStateDto(
                id,
                status != null ? SnackSaleStatus.valueOf(status) : null
        );
    }
}
