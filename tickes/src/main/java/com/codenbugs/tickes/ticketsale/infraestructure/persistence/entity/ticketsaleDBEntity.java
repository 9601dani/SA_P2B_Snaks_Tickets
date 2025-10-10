package com.codenbugs.tickes.ticketsale.infraestructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static lombok.AccessLevel.PRIVATE;


@Entity(name = "ticket_sale")
@Table(name = "ticket_sale", schema = "sale")
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)
public class ticketsaleDBEntity {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID DEFAULT uuid_generate_v4()")
    private UUID id;

    @NonNull
    @Column(name = "showtime_id", nullable = false)
    private UUID showtimeId;

    @NonNull
    @Column(name = "seat_id", nullable = false)
    private UUID seatId;

    @NonNull
    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @NonNull
    @Column(name = "purchase_date", nullable = false)
    private Instant purchaseDate;

    @NonNull
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NonNull
    @Column(name = "discount_percentage", nullable = false, precision = 10, scale = 2)
    private BigDecimal discountPercentage;

    @NonNull
    @Column(name = "price_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal priceTotal;

    @Column(name = "promotion_id")
    private UUID promotionId;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;

}
