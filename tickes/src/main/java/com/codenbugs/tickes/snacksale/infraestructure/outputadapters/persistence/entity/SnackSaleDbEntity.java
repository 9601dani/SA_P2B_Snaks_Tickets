package com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity;

import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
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
public class SnackSaleDbEntity {
    @Id
    @Column(columnDefinition = "CHAR(36)")
    private UUID id;

    @NonNull
    @Column(name = "cinema_id", nullable = false)
    private UUID cinemaId;

    @Column(name = "user_id")
    private UUID userId;

    @NonNull
    @Column(name = "purchase_date", nullable = false)
    private Instant purchaseDate;

    @NonNull
    @Column(name = "total_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private SnackSaleStatus status;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ItemDbEntity> items = new ArrayList<>();

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
