package com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.repository;

import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.entity.SnackDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SnackDBRepository extends JpaRepository<SnackDBEntity, UUID> {
    List<SnackDBEntity> findAllByCinemaId(UUID cinemaId);
}
