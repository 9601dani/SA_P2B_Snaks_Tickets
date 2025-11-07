package com.codenbugs.tickes.snacks.infrastructure.outputadapter;

import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.entity.SnackDBEntity;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.mapper.SnackPersistenceMapper;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.repository.SnackDBRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;


public class SnackRepositoryOutAdapterTest {
    private SnackDBRepository repository;
    private SnackPersistenceMapper mapper;
    private SnackRepositoryOutputAdapter adapter;

    @BeforeEach
    void setUp() {
        repository = mock(SnackDBRepository.class);
        mapper = mock(SnackPersistenceMapper.class);
        adapter = new SnackRepositoryOutputAdapter(repository, mapper);
    }

    @Test
    void shouldSaveSnack() {
        // Arrange
        SnackDomainEntity domain = mock(SnackDomainEntity.class);
        SnackDBEntity entity = mock(SnackDBEntity.class);
        when(mapper.toEntity(domain)).thenReturn(entity);

        // Act
        adapter.save(domain);

        // Assert
        verify(mapper).toEntity(domain);
        verify(repository).save(entity);
    }

    @Test
    void shouldDeleteSnackById() {
        // Arrange
        UUID id = UUID.randomUUID();

        // Act
        adapter.deleteById(id);

        // Assert
        verify(repository).deleteById(id);
    }

    @Test
    void shouldUpdateSnackSuccessfully() {
        // Arrange
        UUID id = UUID.randomUUID();
        SnackDomainEntity domain = new SnackDomainEntity(
                UUID.randomUUID(),
                "url.jpg",
                "Popcorn",
                "Delicious butter popcorn",
                BigDecimal.valueOf(15.0),
                BigDecimal.valueOf(8.0),
                true
        );

        SnackDBEntity existing = new SnackDBEntity();
        when(repository.findById(id)).thenReturn(Optional.of(existing));

        // Act
        adapter.update(id, domain);

        // Assert
        verify(repository).findById(id);
        verify(repository).save(existing);
        assertThat(existing.getName()).isEqualTo("Popcorn");
        assertThat(existing.getDescription()).isEqualTo("Delicious butter popcorn");
        assertThat(existing.getImageUrl()).isEqualTo("url.jpg");
        assertThat(existing.isActive()).isTrue();
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingSnack() {
        // Arrange
        UUID id = UUID.randomUUID();
        SnackDomainEntity domain = mock(SnackDomainEntity.class);
        when(repository.findById(id)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> adapter.update(id, domain))
                .isInstanceOf(EntityNotFount.class)
                .hasMessageContaining("Snack no encontrado para actualizar");
    }

    @Test
    void shouldFindByIdSuccessfully() {
        // Arrange
        UUID id = UUID.randomUUID();
        SnackDBEntity entity = mock(SnackDBEntity.class);
        SnackDomainEntity domain = mock(SnackDomainEntity.class);

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(domain);

        // Act
        Optional<SnackDomainEntity> result = adapter.findById(id);

        // Assert
        assertThat(result).isPresent().contains(domain);
        verify(mapper).toDomain(entity);
    }

    @Test
    void shouldFindAllSnacks() {
        // Arrange
        SnackDBEntity entity = mock(SnackDBEntity.class);
        SnackDomainEntity domain = mock(SnackDomainEntity.class);
        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toDomain(entity)).thenReturn(domain);

        // Act
        List<SnackDomainEntity> result = adapter.findAll();

        // Assert
        assertThat(result).hasSize(1).contains(domain);
    }

    @Test
    void shouldFindAllSnacksByCinemaId() {
        // Arrange
        UUID cinemaId = UUID.randomUUID();
        SnackDBEntity entity = mock(SnackDBEntity.class);
        SnackDomainEntity domain = mock(SnackDomainEntity.class);
        when(repository.findAllByCinemaId(cinemaId)).thenReturn(List.of(entity));
        when(mapper.toDomain(entity)).thenReturn(domain);

        // Act
        List<SnackDomainEntity> result = adapter.findAllByCinemaId(cinemaId);

        // Assert
        assertThat(result).hasSize(1).contains(domain);
        verify(repository).findAllByCinemaId(cinemaId);
    }
}
