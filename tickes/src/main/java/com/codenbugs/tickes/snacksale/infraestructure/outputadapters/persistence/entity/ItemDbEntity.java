package com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static lombok.AccessLevel.PRIVATE;

@Entity(name = "snack_sale_item")
@Table(name = "snack_sale_item", schema = "snack")
@Data
@Builder(toBuilder = true)
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor(access = PRIVATE)
public class ItemDbEntity {
    @Id
    @Column(columnDefinition = "CHAR(36)")
    private UUID id;


    @Column(name = "snack_id", nullable = false)
    private UUID snackId;

    @Column(name = "snack_name", nullable = false)
    private String snackName;

    @NonNull
    @Column(nullable = false)
    private Integer quantity;

    @NonNull
    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "promotion_id")
    private UUID promotionId;

    @NonNull
    @Column(name = "discount_percentage", nullable = false, precision = 10, scale = 2)
    private BigDecimal discountPercentage;

    @NonNull
    @Column(name = "unit_price_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPriceTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private SnackSaleDbEntity order;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;
}
