package com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence;

import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.common.infrastructure.annotation.PersistenceAdapter;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.*;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity.SnackSaleDbEntity;
import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity.mapper.SnackSalePersistenceMapper;
import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.repository.SnackSaleDbRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
public class SnackSaleRepositoryOutputAdapter implements FindingAllSnackSaleOutputPort, FindingSnackSaleByCinemaIdOutputPort,
        FindingSnackSaleByUserIdOutputPort, StoringSnackSaleOutputPort, FindingSnackSaleByIdOutputPort {

    private final SnackSaleDbRepository snackSaleDbRepository;
    private final SnackSalePersistenceMapper snackSalePersistenceMapper;

    @Autowired
    public SnackSaleRepositoryOutputAdapter(SnackSaleDbRepository snackSaleDbRepository, SnackSalePersistenceMapper snackSalePersistenceMapper) {
        this.snackSaleDbRepository = snackSaleDbRepository;
        this.snackSalePersistenceMapper = snackSalePersistenceMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SnacksSaleDomainEntity> findingAllSnackSale() {
        return snackSaleDbRepository.findAll()
                .stream()
                .map(snackSalePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<SnacksSaleDomainEntity> findSnackSaleByCinemaId(UUID cinemaId) {
        return snackSaleDbRepository.findByCinemaId(cinemaId)
                .stream()
                .map(snackSalePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<SnacksSaleDomainEntity> findSnackSaleByUserId(UUID userId) {
        return snackSaleDbRepository.findByUserId(userId)
                .stream()
                .map(snackSalePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public SnacksSaleDomainEntity save(SnacksSaleDomainEntity entity) {
        SnackSaleDbEntity snackSaleDbEntity = snackSalePersistenceMapper.toDbEntity(entity);

        SnackSaleDbEntity saved = snackSaleDbRepository.save(snackSaleDbEntity);

        return snackSalePersistenceMapper.toDomain(saved);
    }

    @Override
    public SnacksSaleDomainEntity findById(UUID id) {
        List<SnacksSaleDomainEntity> list = snackSaleDbRepository.findById(id)
                .stream()
                .map(snackSalePersistenceMapper::toDomain)
                .toList();

        if (list.isEmpty()) {
            throw new EntityNotFount("No existe la orden");
        }

        return list.getFirst();
    }
}
