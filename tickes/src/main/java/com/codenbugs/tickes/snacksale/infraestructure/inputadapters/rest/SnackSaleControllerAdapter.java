package com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest;

import com.codenbugs.tickes.common.infrastructure.annotation.WebAdapter;
import com.codenbugs.tickes.snacksale.application.inputports.*;
import com.codenbugs.tickes.snacksale.application.usecases.createsnacksale.CreateSnackSaleDto;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto.CreateSnackSaleRequestDto;
import com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto.RetryPaymentRequestDto;
import com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto.SnackSaleReponseDto;
import com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto.UpdateStateRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/snacks/sales")
@WebAdapter
public class SnackSaleControllerAdapter {
    private final CreatingSnackSaleInputPort creatingSnackSaleInputPort;
    private final FindingSnackSaleByIdInputPort findingSnackSaleByIdInputPort;
    private final ListingAllSnackSaleByCinemaIdInputPort listingAllSnackSaleByCinemaIdInputPort;
    private final ListingAllSnackSaleByUserIdInputPort listingAllSnackSaleByUserIdInputPort;
    private final ListingAllSnackSaleInputPort listingAllSnackSaleInputPort;
    private final UpdatingStateSnackSaleInputPort updatingStateSnackSaleInputPort;
    private final RetryPaymentInputPort retryPaymentInputPort;

    @Autowired
    public SnackSaleControllerAdapter(CreatingSnackSaleInputPort creatingSnackSaleInputPort, FindingSnackSaleByIdInputPort findingSnackSaleByIdInputPort,
                                      ListingAllSnackSaleByCinemaIdInputPort listingAllSnackSaleByCinemaIdInputPort, ListingAllSnackSaleByUserIdInputPort listingAllSnackSaleByUserIdInputPort,
                                      ListingAllSnackSaleInputPort listingAllSnackSaleInputPort, UpdatingStateSnackSaleInputPort updatingStateSnackSaleInputPort,
                                      RetryPaymentInputPort retryPaymentInputPort) {
        this.creatingSnackSaleInputPort = creatingSnackSaleInputPort;
        this.findingSnackSaleByIdInputPort = findingSnackSaleByIdInputPort;
        this.listingAllSnackSaleByCinemaIdInputPort = listingAllSnackSaleByCinemaIdInputPort;
        this.listingAllSnackSaleByUserIdInputPort = listingAllSnackSaleByUserIdInputPort;
        this.listingAllSnackSaleInputPort = listingAllSnackSaleInputPort;
        this.updatingStateSnackSaleInputPort = updatingStateSnackSaleInputPort;
        this.retryPaymentInputPort = retryPaymentInputPort;
    }

    @Operation(
            summary = "Crear nueva orden",
            description = "Devuelve la información de la orden correspondiente al username dado."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Orden creada"),
            @ApiResponse(responseCode = "404", description = "Orden no creada")
    })
    @PostMapping
    @Transactional
    public ResponseEntity<SnackSaleReponseDto> createOrder(@RequestBody CreateSnackSaleRequestDto dto){
        CreateSnackSaleDto objectAdaptedFromRestToDomain = dto.toDto();


        SnacksSaleDomainEntity order = creatingSnackSaleInputPort.create(objectAdaptedFromRestToDomain);

        SnackSaleReponseDto response = SnackSaleReponseDto.fromDomain(order);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Obtener las ordenes",
            description = "Devuelve la información de todas las ordenes correspondientes."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ordenes encontradas"),
            @ApiResponse(responseCode = "404", description = "Ordenes no encontradas")
    })
    @GetMapping
    @Transactional
    public ResponseEntity<List<SnackSaleReponseDto>> getAllOrdes() {
        List<SnackSaleReponseDto> orders = listingAllSnackSaleInputPort.getAllSnacksSale()
                .stream()
                .map(SnackSaleReponseDto::fromDomain)
                .toList();

        return ResponseEntity.ok(orders);
    }

    @Operation(
            summary = "Busca la orden",
            description = "Devuelve la orden si existe."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Orden encontrada"),
            @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    @GetMapping("/{id}")
    @Transactional
    public ResponseEntity<SnackSaleReponseDto> getOrderById(@PathVariable String id) {
        SnacksSaleDomainEntity order = findingSnackSaleByIdInputPort.findById(UUID.fromString(id));

        return ResponseEntity.ok(SnackSaleReponseDto.fromDomain(order));
    }

    @Operation(
            summary = "Editar el estado de una orden",
            description = "Devuelve la orden actualizada, como ya pagada."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Orden pagada"),
            @ApiResponse(responseCode = "404", description = "Orden no pagada")
    })
    @PutMapping("/status")
    @Transactional
    public ResponseEntity<SnackSaleReponseDto> updateStatus(@RequestBody UpdateStateRequestDto dto) {
        SnacksSaleDomainEntity order = updatingStateSnackSaleInputPort.updateState(dto.toApplicationDto());
        return ResponseEntity.ok(SnackSaleReponseDto.fromDomain(order));
    }

    @Operation(
            summary = "Busca las ordenes por cinema",
            description = "Devuelve las ordenes si existen."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ordenes encontradas"),
            @ApiResponse(responseCode = "404", description = "Ordenes no encontradas")
    })
    @GetMapping("/cinema/{id}")
    @Transactional
    public ResponseEntity<List<SnackSaleReponseDto>> getOrderByCinemaId(@PathVariable String id) {
        List<SnackSaleReponseDto> order = listingAllSnackSaleByCinemaIdInputPort.getAllSnacksSaleCinemaId(UUID.fromString(id))
                .stream()
                .map(SnackSaleReponseDto::fromDomain)
                .toList();

        return ResponseEntity.ok(order);
    }

    @Operation(
            summary = "Busca las ordenes por usuario",
            description = "Devuelve las ordenes si existen."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ordenes encontradas"),
            @ApiResponse(responseCode = "404", description = "Ordenes no encontradas")
    })
    @GetMapping("/user/{id}")
    @Transactional
    public ResponseEntity<List<SnackSaleReponseDto>> getOrderByUserId(@PathVariable String id) {
        List<SnackSaleReponseDto> order = listingAllSnackSaleByUserIdInputPort.getAllSnacksSaleByUserId(UUID.fromString(id))
                .stream()
                .map(SnackSaleReponseDto::fromDomain)
                .toList();

        return ResponseEntity.ok(order);
    }

    @PutMapping("/{id}/retry-payment")
    @Transactional
    public ResponseEntity<SnackSaleReponseDto> retryPayment(
            @PathVariable String id,
            @RequestBody
            RetryPaymentRequestDto request) {

        System.out.println("id: " + id);

        SnacksSaleDomainEntity ad = retryPaymentInputPort.retryPayment(
                UUID.fromString(id),
                request.getWalletId()
        );

        SnackSaleReponseDto response = SnackSaleReponseDto.fromDomain(ad);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
