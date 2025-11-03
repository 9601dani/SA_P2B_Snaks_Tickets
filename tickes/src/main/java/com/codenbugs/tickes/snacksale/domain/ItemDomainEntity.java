package com.codenbugs.tickes.snacksale.domain;

import com.codenbugs.tickes.common.application.annotations.DomainEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@DomainEntity
@Getter
@Setter
public class ItemDomainEntity {

    private UUID id;
    private UUID snackSale;
    private UUID snackId;
    private String snackName;
    private Integer quantity;
    private BigDecimal unitPrice;
    private final UUID promotionId;
    private BigDecimal discountPercentage;
    private BigDecimal unitPriceTotal;

    public ItemDomainEntity(UUID id, UUID snackSale, UUID snackId, String snackName, Integer quantity, BigDecimal unitPrice, UUID promotionId, BigDecimal discountPercentage, BigDecimal unitPriceTotal) {
        this.id = id;
        this.snackSale = snackSale;
        this.snackId = snackId;
        this.snackName = snackName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.promotionId = promotionId;
        this.discountPercentage = discountPercentage;
        this.unitPriceTotal = unitPriceTotal;
    }

    public ItemDomainEntity(
            UUID snackSale,
            UUID snackId,
            String snackName,
            Integer quantity,
            BigDecimal unitPrice,
            UUID promotionId,
            BigDecimal discountPercentage
    ) {
        this(
                null,
                snackSale,
                snackId,
                snackName,
                quantity,
                unitPrice,
                promotionId,
                discountPercentage,
                calculateTotal(unitPrice, quantity, discountPercentage)
        );
    }

    private static BigDecimal calculateTotal(BigDecimal unitPrice, Integer quantity, BigDecimal discountPercentage) {
        if (unitPrice == null || quantity == null || discountPercentage == null)
            return BigDecimal.ZERO;

        BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
        BigDecimal discountFactor = BigDecimal.ONE.subtract(discountPercentage);
        return subtotal.multiply(discountFactor);
    }
}
