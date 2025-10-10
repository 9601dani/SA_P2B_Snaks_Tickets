package com.codenbugs.tickes.snack.infraestructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static lombok.AccessLevel.PRIVATE;

@Entity(name = "snack")
@Table(name = "snack", schema = "snack")
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)
public class SnackDBEntity {
    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID DEFAULT uuid_generate_v4()")
    private UUID id;

    @NonNull
    @Column(name = "cinema_id", nullable = false)
    private UUID cinemaId;

    @NonNull
    @Column(name = "imageurl", length = 255, nullable = false)
    private String imageUrl;

    @NonNull
    @Column(length = 255, nullable = false)
    private String name;

    @NonNull
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NonNull
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal cost;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
