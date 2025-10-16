package com.codenbugs.tickes.snacks.application.usecase.listhotels;

import com.codenbugs.tickes.snacks.application.ports.input.ListAllsnackInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.FindingAllsnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListAllsnackUseCase implements ListAllsnackInputPort {

    private final FindingAllsnackOutputPort output;

    public ListAllsnackUseCase(FindingAllsnackOutputPort output) {
        this.output = output;
    }

    @Override
    public List<SnackDomainEntity> listAll() {
        return output.findAll();
    }
}
