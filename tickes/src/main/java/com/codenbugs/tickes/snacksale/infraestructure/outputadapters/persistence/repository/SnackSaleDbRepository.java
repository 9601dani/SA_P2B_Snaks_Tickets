package com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.repository;

import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity.SnackSaleDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SnackSaleDbRepository extends JpaRepository<SnackSaleDbEntity, UUID> {
    List<SnackSaleDbEntity> findByCinemaId(UUID snackSaleId);

    List<SnackSaleDbEntity> findByUserId(UUID userId);
}
