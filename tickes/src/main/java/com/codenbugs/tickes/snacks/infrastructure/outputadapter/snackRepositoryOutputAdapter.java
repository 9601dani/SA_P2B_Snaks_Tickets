package com.codenbugs.tickes.snacks.infrastructure.outputadapter;

import com.codenbugs.tickes.snacks.application.ports.output.*;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.entity.snackDBEntity;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.mapper.snackMapper;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.repository.snackDBRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class snackRepositoryOutputAdapter implements SavesnackOutputPort, DeletesnackOutputPort, UpdatesnackOutputPort, FindsnackByIdOutputPort, FindingAllsnackOutputPort {

    private final snackDBRepository repository;

    public snackRepositoryOutputAdapter(snackDBRepository repository) {
        this.repository = repository;
    }

    @Override
    public SnackDomainEntity save(SnackDomainEntity snack) {
        snackDBEntity entity = snackMapper.toEntity(snack);
        snackDBEntity persisted = repository.save(entity);
        return snackMapper.toDomain(persisted);
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }

    @Override
    public SnackDomainEntity update(SnackDomainEntity snack) {
        if (snack.getId() == null || !repository.existsById(snack.getId())) {
            return null;
        }
        snackDBEntity entity = snackMapper.toEntity(snack);
        snackDBEntity persisted = repository.save(entity);
        return snackMapper.toDomain(persisted);
    }

    @Override
    public java.util.Optional<SnackDomainEntity> findById(UUID id) {
        return repository.findById(id).map(snackMapper::toDomain);
    }

    @Override
    public List<SnackDomainEntity> findAll() {
        return repository.findAll().stream().map(snackMapper::toDomain).collect(Collectors.toList());
    }
}
