package com.codenbugs.tickes.snacks.infrastructure.inputadapter.rest;

import com.codenbugs.tickes.snacks.application.ports.input.*;
import com.codenbugs.tickes.snacks.application.usecase.create.CreateSnackCase;
import com.codenbugs.tickes.snacks.application.usecase.update.UpdateSnackCase;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.SnackRequestDto;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.SnackResponseDto;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.SnackUpdateRequestDto;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.mapper.SnackMapperRest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SnackControllerAdapterTest {
    @Mock
    private CreateSnackInputPort createUseCase;
    @Mock
    private ListAllSnackInputPort listAllUseCase;
    @Mock
    private GetSnackByIdInputPort getByIdUseCase;
    @Mock
    private UpdateSnackInputPort updateUseCase;
    @Mock
    private DeleteSnackInputPort deleteUseCase;
    @Mock
    private SnackMapperRest snackMapperRest;
    @Mock
    private ListAllSnackByCinemaIdInputPort listAllByCinemaIdUseCase;

    @InjectMocks
    private SnackControllerAdapter controller;

    private SnackDomainEntity domainEntity;
    private SnackResponseDto responseDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        domainEntity = new SnackDomainEntity(
                UUID.randomUUID(),
                UUID.randomUUID(),
                "https://image.png",
                "Popcorn",
                "Delicious buttery popcorn",
                new BigDecimal("25.00"),
                new BigDecimal("10.00"),
                true,
                Instant.now(),
                Instant.now()
        );

        responseDto = new SnackResponseDto(
                UUID.randomUUID(),
                domainEntity.getCinemaId(),
                domainEntity.getImageUrl(),
                domainEntity.getName(),
                domainEntity.getPrice(),
                domainEntity.getCost(),
                domainEntity.getDescription(),
                domainEntity.isActive(),
                domainEntity.getCreatedAt(),
                domainEntity.getUpdatedAt()
        );
    }

    @Test
    void shouldCreateSnackSuccessfully() {
        SnackRequestDto dto = new SnackRequestDto(
                domainEntity.getCinemaId(),
                domainEntity.getImageUrl(),
                domainEntity.getName(),
                domainEntity.getDescription(),
                domainEntity.getPrice(),
                domainEntity.getCost()
        );

        doNothing().when(createUseCase).create(any(CreateSnackCase.class));

        ResponseEntity<Void> response = controller.create(dto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        verify(createUseCase, times(1)).create(any(CreateSnackCase.class));
    }

    @Test
    void shouldListAllSnacks() {
        when(listAllUseCase.listAll()).thenReturn(List.of(domainEntity));
        when(snackMapperRest.toResponse(domainEntity)).thenReturn(responseDto);

        ResponseEntity<List<SnackResponseDto>> response = controller.listAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        verify(listAllUseCase).listAll();
        verify(snackMapperRest).toResponse(domainEntity);
    }

    @Test
    void shouldListAllSnacksByCinemaId() {
        UUID cinemaId = domainEntity.getCinemaId();
        when(listAllByCinemaIdUseCase.listAllByCinemaId(cinemaId)).thenReturn(List.of(domainEntity));
        when(snackMapperRest.toResponse(domainEntity)).thenReturn(responseDto);

        ResponseEntity<List<SnackResponseDto>> response = controller.listAllByCinemaId(cinemaId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        verify(listAllByCinemaIdUseCase).listAllByCinemaId(cinemaId);
        verify(snackMapperRest).toResponse(domainEntity);
    }

    @Test
    void shouldGetSnackById() {
        UUID id = domainEntity.getId();
        when(getByIdUseCase.getById(id)).thenReturn(domainEntity);
        when(snackMapperRest.toResponse(domainEntity)).thenReturn(responseDto);

        ResponseEntity<SnackResponseDto> response = controller.getById(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(responseDto, response.getBody());
        verify(getByIdUseCase).getById(id);
    }

    @Test
    void shouldUpdateSnackSuccessfully() {
        UUID id = UUID.randomUUID();
        SnackUpdateRequestDto dto = new SnackUpdateRequestDto(
                domainEntity.getCinemaId(),
                domainEntity.getImageUrl(),
                domainEntity.getName(),
                domainEntity.getDescription(),
                domainEntity.getPrice(),
                domainEntity.getCost(),
                true
        );

        doNothing().when(updateUseCase).update(eq(id), any(UpdateSnackCase.class));

        ResponseEntity<Void> response = controller.update(id, dto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(updateUseCase).update(eq(id), any(UpdateSnackCase.class));
    }

    @Test
    void shouldDeleteSnackSuccessfully() {
        UUID id = UUID.randomUUID();
        doNothing().when(deleteUseCase).delete(id);

        ResponseEntity<Void> response = controller.delete(id);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(deleteUseCase).delete(id);
    }
}
