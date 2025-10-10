package com.codenbugs.tickes.snack.infraestructure.persistence.repository;

import com.codenbugs.tickes.snack.infraestructure.persistence.entity.SnackDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface snackDBRepository extends JpaRepository<SnackDBEntity, UUID> {

}
