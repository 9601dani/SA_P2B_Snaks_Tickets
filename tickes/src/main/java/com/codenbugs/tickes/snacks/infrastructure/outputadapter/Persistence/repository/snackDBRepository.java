package com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.repository;

import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.entity.snackDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface snackDBRepository extends JpaRepository<snackDBEntity, UUID> {
}
