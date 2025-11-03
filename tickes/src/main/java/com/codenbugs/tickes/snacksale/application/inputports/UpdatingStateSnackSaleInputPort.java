package com.codenbugs.tickes.snacksale.application.inputports;

import com.codenbugs.tickes.snacksale.application.usecases.updatestate.UpdateStateDto;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;

public interface UpdatingStateSnackSaleInputPort {
    SnacksSaleDomainEntity updateState(UpdateStateDto dto);
}
