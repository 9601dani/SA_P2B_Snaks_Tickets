package com.codenbugs.tickes.snacksaleitem.infraestructure.persistence.repository;

import com.codenbugs.tickes.snacksaleitem.infraestructure.persistence.entity.snacksaleItemDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface snacksaleItemDBRepository extends JpaRepository<snacksaleItemDBEntity, UUID> {


}
