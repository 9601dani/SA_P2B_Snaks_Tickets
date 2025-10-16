package com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(schema = "snack", name = "snack")
public class snackDBEntity {

    // getters and setters
    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(name = "cinema_id", columnDefinition = "uuid", nullable = false)
    private UUID cinemaId;

    @Column(name = "imageurl", nullable = false)
    private String imageurl;

    private String name;

    private BigDecimal price;

    private BigDecimal cost;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        if (id == null) id = UUID.randomUUID();
        if (createdAt == null) createdAt = OffsetDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = OffsetDateTime.now();
    }

}
