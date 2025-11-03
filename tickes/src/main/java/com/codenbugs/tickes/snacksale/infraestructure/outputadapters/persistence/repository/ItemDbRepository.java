package com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.repository;

import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity.ItemDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ItemDbRepository extends JpaRepository<ItemDbEntity, UUID> {
}
