package com.codenbugs.tickes.snacks.infrastructure.inputadapter.rest;

import com.codenbugs.tickes.snacks.application.ports.input.*;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.snackRequestDto;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.snackResponseDto;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.mapper.snackMapperRest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/v1/api/snacks")
public class snackControllerAdapter {

    private final CreatesnackInputPort createUseCase;
    private final ListAllsnackInputPort listAllUseCase;
    private final GetsnackByIdInputPort getByIdUseCase;
    private final UpdatesnackInputPort updateUseCase;
    private final DeletesnackInputPort deleteUseCase;

    public snackControllerAdapter(CreatesnackInputPort createUseCase,
                                  ListAllsnackInputPort listAllUseCase,
                                  GetsnackByIdInputPort getByIdUseCase,
                                  UpdatesnackInputPort updateUseCase,
                                  DeletesnackInputPort deleteUseCase) {
        this.createUseCase = createUseCase;
        this.listAllUseCase = listAllUseCase;
        this.getByIdUseCase = getByIdUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
    }

    @PostMapping
    public ResponseEntity<snackResponseDto> create(@Valid @RequestBody snackRequestDto dto) {
        SnackDomainEntity domain = snackMapperRest.toDomain(dto);
        SnackDomainEntity created = createUseCase.create(domain);
        snackResponseDto resp = snackMapperRest.toResponse(created);
        return ResponseEntity.created(URI.create("/api/snacks/"+resp.getId())).body(resp);
    }

    @GetMapping
    public ResponseEntity<List<snackResponseDto>> listAll() {
        List<snackResponseDto> list = listAllUseCase.listAll().stream().map(snackMapperRest::toResponse).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<snackResponseDto> getById(@PathVariable UUID id) {
        SnackDomainEntity s = getByIdUseCase.getById(id);
        if (s == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(snackMapperRest.toResponse(s));
    }

    @PutMapping("/{id}")
    public ResponseEntity<snackResponseDto> update(@PathVariable UUID id, @Valid @RequestBody snackRequestDto dto) {
        SnackDomainEntity domain = snackMapperRest.toDomain(dto);
        domain.setId(id);
        SnackDomainEntity updated = updateUseCase.update(domain);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(snackMapperRest.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
