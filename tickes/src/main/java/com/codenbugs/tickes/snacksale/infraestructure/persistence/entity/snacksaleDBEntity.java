package com.codenbugs.tickes.snacksale.infraestructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static lombok.AccessLevel.PRIVATE;

@Entity(name = "snack_sale")
@Table(name = "snack_sale", schema = "snack")
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)
public class snacksaleDBEntity {
    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID DEFAULT uuid_generate_v4()")
    private UUID id;

    @NonNull
    @Column(name = "cinema_id", nullable = false)
    private UUID cinemaId;

    @Column(name = "user_id")
    private UUID userId;

    @NonNull
    @Column(name = "purchase_date", nullable = false)
    private Instant purchaseDate;

    @Column(name = "promotion_id")
    private UUID promotionId;

    @NonNull
    @Column(name = "total_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
