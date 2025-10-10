package com.codenbugs.tickes.ticketsale.infraestructure.persistence.repository;

import com.codenbugs.tickes.ticketsale.infraestructure.persistence.entity.ticketsaleDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ticketsaleDBRepository extends JpaRepository<ticketsaleDBEntity, UUID> {


}
