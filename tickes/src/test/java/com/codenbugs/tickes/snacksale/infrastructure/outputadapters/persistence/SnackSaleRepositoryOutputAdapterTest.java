package com.codenbugs.tickes.snacksale.infrastructure.outputadapters.persistence;

import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.SnackSaleRepositoryOutputAdapter;
import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity.SnackSaleDbEntity;
import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity.mapper.SnackSalePersistenceMapper;
import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.repository.SnackSaleDbRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SnackSaleRepositoryOutputAdapterTest {
    private SnackSaleDbRepository dbRepositoryMock;
    private SnackSalePersistenceMapper mapperMock;
    private SnackSaleRepositoryOutputAdapter adapter;

    @BeforeEach
    void setUp() {
        dbRepositoryMock = mock(SnackSaleDbRepository.class);
        mapperMock = mock(SnackSalePersistenceMapper.class);
        adapter = new SnackSaleRepositoryOutputAdapter(dbRepositoryMock, mapperMock);
    }

    private SnacksSaleDomainEntity domainSample(UUID id) {
        return new SnacksSaleDomainEntity(
                id,
                UUID.randomUUID(),
                UUID.randomUUID(),
                null,
                BigDecimal.valueOf(100),
                null,
                null,
                UUID.randomUUID()
        );
    }

    private SnackSaleDbEntity dbSample(UUID id) {
        return SnackSaleDbEntity.builder()
                .id(id)
                .cinemaId(UUID.randomUUID())
                .userId(UUID.randomUUID())
                .purchaseDate(Instant.now())
                .totalPrice(BigDecimal.valueOf(100))
                .status(SnackSaleStatus.PENDING_PAYMENT)
                .items(new ArrayList<>())
                .build();
    }

    @Test
    void findingAllSnackSale_ShouldReturnMappedList() {
        SnackSaleDbEntity dbEntity = dbSample(UUID.randomUUID());
        SnacksSaleDomainEntity domainEntity = domainSample(dbEntity.getId());

        when(dbRepositoryMock.findAll()).thenReturn(List.of(dbEntity));
        when(mapperMock.toDomain(dbEntity)).thenReturn(domainEntity);

        List<SnacksSaleDomainEntity> result = adapter.findingAllSnackSale();

        assertEquals(1, result.size());
        assertEquals(domainEntity, result.get(0));
        verify(dbRepositoryMock).findAll();
        verify(mapperMock).toDomain(dbEntity);
    }

    @Test
    void findSnackSaleByCinemaId_ShouldReturnMappedList() {
        UUID cinemaId = UUID.randomUUID();
        SnackSaleDbEntity dbEntity = dbSample(UUID.randomUUID());
        SnacksSaleDomainEntity domainEntity = domainSample(dbEntity.getId());

        when(dbRepositoryMock.findByCinemaId(cinemaId)).thenReturn(List.of(dbEntity));
        when(mapperMock.toDomain(dbEntity)).thenReturn(domainEntity);

        List<SnacksSaleDomainEntity> result = adapter.findSnackSaleByCinemaId(cinemaId);

        assertEquals(1, result.size());
        assertEquals(domainEntity, result.get(0));
        verify(dbRepositoryMock).findByCinemaId(cinemaId);
        verify(mapperMock).toDomain(dbEntity);
    }

    @Test
    void findSnackSaleByUserId_ShouldReturnMappedList() {
        UUID userId = UUID.randomUUID();
        SnackSaleDbEntity dbEntity = dbSample(UUID.randomUUID());
        SnacksSaleDomainEntity domainEntity = domainSample(dbEntity.getId());

        when(dbRepositoryMock.findByUserId(userId)).thenReturn(List.of(dbEntity));
        when(mapperMock.toDomain(dbEntity)).thenReturn(domainEntity);

        List<SnacksSaleDomainEntity> result = adapter.findSnackSaleByUserId(userId);

        assertEquals(1, result.size());
        assertEquals(domainEntity, result.get(0));
        verify(dbRepositoryMock).findByUserId(userId);
        verify(mapperMock).toDomain(dbEntity);
    }

    @Test
    void save_ShouldMapAndReturnSavedEntity() {
        SnacksSaleDomainEntity domainEntity = domainSample(UUID.randomUUID());
        SnackSaleDbEntity dbEntity = dbSample(domainEntity.getId());

        when(mapperMock.toDbEntity(domainEntity)).thenReturn(dbEntity);
        when(dbRepositoryMock.save(dbEntity)).thenReturn(dbEntity);
        when(mapperMock.toDomain(dbEntity)).thenReturn(domainEntity);

        SnacksSaleDomainEntity saved = adapter.save(domainEntity);

        assertEquals(domainEntity, saved);
        verify(mapperMock).toDbEntity(domainEntity);
        verify(dbRepositoryMock).save(dbEntity);
        verify(mapperMock).toDomain(dbEntity);
    }

    @Test
    void findById_WhenFound_ShouldReturnDomain() {
        UUID id = UUID.randomUUID();
        SnackSaleDbEntity dbEntity = dbSample(id);
        SnacksSaleDomainEntity domainEntity = domainSample(id);

        when(dbRepositoryMock.findById(id)).thenReturn(Optional.of(dbEntity));
        when(mapperMock.toDomain(dbEntity)).thenReturn(domainEntity);

        SnacksSaleDomainEntity result = adapter.findById(id);

        assertEquals(domainEntity, result);
        verify(dbRepositoryMock).findById(id);
        verify(mapperMock).toDomain(dbEntity);
    }

    @Test
    void findById_WhenNotFound_ShouldThrowEntityNotFount() {
        UUID id = UUID.randomUUID();
        when(dbRepositoryMock.findById(id)).thenReturn(Optional.empty());

        EntityNotFount exception = assertThrows(EntityNotFount.class, () -> adapter.findById(id));
        assertEquals("No existe la orden", exception.getMessage());
    }
}
