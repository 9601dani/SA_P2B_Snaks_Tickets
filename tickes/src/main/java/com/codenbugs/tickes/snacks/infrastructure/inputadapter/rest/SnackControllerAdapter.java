package com.codenbugs.tickes.snacks.infrastructure.inputadapter.rest;

import com.codenbugs.tickes.common.infrastructure.annotation.WebAdapter;
import com.codenbugs.tickes.snacks.application.ports.input.*;
import com.codenbugs.tickes.snacks.application.usecase.create.CreateSnackCase;
import com.codenbugs.tickes.snacks.application.usecase.update.UpdateSnackCase;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.SnackRequestDto;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.SnackResponseDto;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.SnackUpdateRequestDto;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.mapper.SnackMapperRest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/snacks")
@WebAdapter
@RequiredArgsConstructor
public class SnackControllerAdapter {

    private final CreateSnackInputPort createUseCase;
    private final ListAllSnackInputPort listAllUseCase;
    private final GetSnackByIdInputPort getByIdUseCase;
    private final UpdateSnackInputPort updateUseCase;
    private final DeleteSnackInputPort deleteUseCase;
    private final SnackMapperRest snackMapperRest;
    private final ListAllSnackByCinemaIdInputPort listAllByCinemaIdUseCase;


    @PostMapping
    @Transactional
    public ResponseEntity<Void> create(@Valid @RequestBody SnackRequestDto dto) {
        CreateSnackCase snackCase = dto.toCase();
        createUseCase.create(snackCase);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<SnackResponseDto>> listAll() {
        List<SnackResponseDto> list = listAllUseCase
                .listAll()
                .stream()
                .map(snackMapperRest::toResponse)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/cinema/{cinemaId}")
    public ResponseEntity<List<SnackResponseDto>> listAllByCinemaId(@PathVariable UUID cinemaId) {
        List<SnackResponseDto> list = listAllByCinemaIdUseCase
                .listAllByCinemaId(cinemaId)
                .stream()
                .map(snackMapperRest::toResponse)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SnackResponseDto> getById(@PathVariable UUID id) {
        SnackDomainEntity s = getByIdUseCase.getById(id);
        return ResponseEntity.ok(snackMapperRest.toResponse(s));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable UUID id, @Valid @RequestBody SnackUpdateRequestDto dto) {
        UpdateSnackCase updateSnackCase =  dto.toCase();
        updateUseCase.update(id, updateSnackCase);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
