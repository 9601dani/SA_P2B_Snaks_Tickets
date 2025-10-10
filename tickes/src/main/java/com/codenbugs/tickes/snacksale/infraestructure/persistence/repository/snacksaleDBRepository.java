package com.codenbugs.tickes.snacksale.infraestructure.persistence.repository;

import com.codenbugs.tickes.snacksale.infraestructure.persistence.entity.snacksaleDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface snacksaleDBRepository extends JpaRepository<snacksaleDBEntity, UUID> {
}
