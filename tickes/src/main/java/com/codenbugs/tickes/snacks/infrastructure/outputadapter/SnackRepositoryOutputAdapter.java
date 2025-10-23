package com.codenbugs.tickes.snacks.infrastructure.outputadapter;

import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.tickes.snacks.application.ports.output.*;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.entity.SnackDBEntity;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.mapper.SnackPersistenceMapper;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.repository.SnackDBRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@PersistenceAdapter
@RequiredArgsConstructor
public class SnackRepositoryOutputAdapter implements SaveSnackOutputPort, DeleteSnackOutputPort,
        UpdateSnackOutputPort, FindSnackByIdOutputPort, FindingAllSnackOutputPort, FindingAllByCinemaIdSnackOutputPort {

    private final SnackDBRepository repository;
    private final SnackPersistenceMapper mapper;


    @Override
    public void save(SnackDomainEntity snack) {
        SnackDBEntity entity = mapper.toEntity(snack);
        repository.save(entity);
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }

    @Override
    public void update(UUID id, SnackDomainEntity snack) {
        SnackDBEntity update = repository.findById(id)
                        .orElseThrow(()-> new EntityNotFount("Snack no encontrado para actualizar"));

        update.setActive(snack.isActive());
        update.setName(snack.getName());
        update.setDescription(snack.getDescription());
        update.setPrice(snack.getPrice());
        update.setCost(snack.getCost());
        update.setImageUrl(snack.getImageUrl());

        repository.save(update);
    }

    @Override
    public Optional<SnackDomainEntity> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<SnackDomainEntity> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<SnackDomainEntity> findAllByCinemaId(UUID cinemaId) {
        return repository.findAllByCinemaId(cinemaId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
