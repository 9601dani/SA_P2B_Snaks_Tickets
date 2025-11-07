package com.codenbugs.tickes.snacksale.infrastructure.inputadapters.rest;

import com.codenbugs.tickes.snacksale.application.inputports.*;
import com.codenbugs.tickes.snacksale.application.usecases.createsnacksale.CreateSnackSaleDto;
import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.SnackSaleControllerAdapter;
import com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto.CreateSnackSaleRequestDto;
import com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto.RetryPaymentRequestDto;
import com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto.SnackSaleReponseDto;
import com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto.UpdateStateRequestDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class SnackSaleControllerAdapterTest {
    private CreatingSnackSaleInputPort createMock;
    private FindingSnackSaleByIdInputPort findByIdMock;
    private ListingAllSnackSaleByCinemaIdInputPort listByCinemaMock;
    private ListingAllSnackSaleByUserIdInputPort listByUserMock;
    private ListingAllSnackSaleInputPort listAllMock;
    private UpdatingStateSnackSaleInputPort updateStateMock;
    private RetryPaymentInputPort retryPaymentMock;

    private SnackSaleControllerAdapter controller;

    @BeforeEach
    void setUp() {
        createMock = mock(CreatingSnackSaleInputPort.class);
        findByIdMock = mock(FindingSnackSaleByIdInputPort.class);
        listByCinemaMock = mock(ListingAllSnackSaleByCinemaIdInputPort.class);
        listByUserMock = mock(ListingAllSnackSaleByUserIdInputPort.class);
        listAllMock = mock(ListingAllSnackSaleInputPort.class);
        updateStateMock = mock(UpdatingStateSnackSaleInputPort.class);
        retryPaymentMock = mock(RetryPaymentInputPort.class);

        controller = new SnackSaleControllerAdapter(
                createMock, findByIdMock, listByCinemaMock, listByUserMock,
                listAllMock, updateStateMock, retryPaymentMock
        );
    }

    private SnacksSaleDomainEntity mockOrder(UUID id) {
        return new SnacksSaleDomainEntity(
                id,
                UUID.randomUUID(),
                UUID.randomUUID(),
                Instant.now(),
                BigDecimal.valueOf(100),
                SnackSaleStatus.PENDING_PAYMENT,
                List.of(),
                UUID.randomUUID()
        );
    }

    @Test
    void createOrder_ShouldReturnCreatedOrder() {
        UUID id = UUID.randomUUID();
        SnacksSaleDomainEntity order = mockOrder(id);

        CreateSnackSaleRequestDto requestDto = new CreateSnackSaleRequestDto(
                UUID.randomUUID(), UUID.randomUUID(), BigDecimal.valueOf(50), List.of(), UUID.randomUUID()
        );

        when(createMock.create(any(CreateSnackSaleDto.class))).thenReturn(order);

        ResponseEntity<SnackSaleReponseDto> response = controller.createOrder(requestDto);

        assertEquals(201, response.getStatusCodeValue());
        assertEquals(id, response.getBody().getId());
        verify(createMock, times(1)).create(any(CreateSnackSaleDto.class));
    }

    @Test
    void getAllOrders_ShouldReturnList() {
        SnacksSaleDomainEntity order = mockOrder(UUID.randomUUID());
        when(listAllMock.getAllSnacksSale()).thenReturn(List.of(order));

        ResponseEntity<List<SnackSaleReponseDto>> response = controller.getAllOrdes();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        verify(listAllMock, times(1)).getAllSnacksSale();
    }

    @Test
    void getOrderById_ShouldReturnOrder() {
        UUID id = UUID.randomUUID();
        SnacksSaleDomainEntity order = mockOrder(id);
        when(findByIdMock.findById(id)).thenReturn(order);

        ResponseEntity<SnackSaleReponseDto> response = controller.getOrderById(id.toString());

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(id, response.getBody().getId());
        verify(findByIdMock, times(1)).findById(id);
    }

    @Test
    void updateStatus_ShouldReturnUpdatedOrder() {
        UUID id = UUID.randomUUID();
        SnacksSaleDomainEntity updated = mockOrder(id);
        updated.setStatus(SnackSaleStatus.PAID);

        UpdateStateRequestDto requestDto = new UpdateStateRequestDto(id, "PAID");

        when(updateStateMock.updateState(any())).thenReturn(updated);

        ResponseEntity<SnackSaleReponseDto> response = controller.updateStatus(requestDto);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(SnackSaleStatus.PAID, response.getBody().getStatus());
        verify(updateStateMock, times(1)).updateState(any());
    }

    @Test
    void getOrderByCinemaId_ShouldReturnList() {
        UUID cinemaId = UUID.randomUUID();
        SnacksSaleDomainEntity order = mockOrder(UUID.randomUUID());
        when(listByCinemaMock.getAllSnacksSaleCinemaId(cinemaId)).thenReturn(List.of(order));

        ResponseEntity<List<SnackSaleReponseDto>> response = controller.getOrderByCinemaId(cinemaId.toString());

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        verify(listByCinemaMock, times(1)).getAllSnacksSaleCinemaId(cinemaId);
    }

    @Test
    void getOrderByUserId_ShouldReturnList() {
        UUID userId = UUID.randomUUID();
        SnacksSaleDomainEntity order = mockOrder(UUID.randomUUID());
        when(listByUserMock.getAllSnacksSaleByUserId(userId)).thenReturn(List.of(order));

        ResponseEntity<List<SnackSaleReponseDto>> response = controller.getOrderByUserId(userId.toString());

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        verify(listByUserMock, times(1)).getAllSnacksSaleByUserId(userId);
    }

    @Test
    void retryPayment_ShouldReturnOrder() {
        UUID id = UUID.randomUUID();
        UUID walletId = UUID.randomUUID();
        SnacksSaleDomainEntity order = mockOrder(id);

        RetryPaymentRequestDto requestDto = new RetryPaymentRequestDto(walletId);

        when(retryPaymentMock.retryPayment(id, walletId)).thenReturn(order);

        ResponseEntity<SnackSaleReponseDto> response = controller.retryPayment(id.toString(), requestDto);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(id, response.getBody().getId());
        verify(retryPaymentMock, times(1)).retryPayment(id, walletId);
    }
}
