package com.codenbugs.tickes.snacksale.application.inputports;

import com.codenbugs.tickes.snacksale.application.usecases.createsnacksale.CreateSnackSaleDto;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;

public interface CreatingSnackSaleInputPort {
    SnacksSaleDomainEntity create(CreateSnackSaleDto dto);
}
