package com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity.mapper;

import com.codenbugs.tickes.snacksale.domain.ItemDomainEntity;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity.ItemDbEntity;
import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.persistence.entity.SnackSaleDbEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class SnackSalePersistenceMapper {

    public SnackSaleDbEntity toDbEntity(SnacksSaleDomainEntity domain) {
        if (domain == null) return null;

        SnackSaleDbEntity entity = new SnackSaleDbEntity();
        entity.setId(domain.getId());
        entity.setCinemaId(domain.getCinemaId());
        entity.setUserId(domain.getUserId());
        entity.setPurchaseDate(domain.getPurchaseDate());
        entity.setTotalPrice(domain.getTotalPrice());
        entity.setStatus(domain.getStatus());

        if (domain.getItems() != null && !domain.getItems().isEmpty()) {
            List<ItemDbEntity> itemEntities = toItemDbList(domain.getItems(), entity);
            entity.setItems(itemEntities);
        }

        return entity;
    }

    public SnacksSaleDomainEntity toDomain(SnackSaleDbEntity entity) {
        if (entity == null) return null;

        List<ItemDomainEntity> items = toItemDomainList(entity.getItems());

        return new SnacksSaleDomainEntity(
                entity.getId(),
                entity.getCinemaId(),
                entity.getUserId(),
                entity.getPurchaseDate(),
                entity.getTotalPrice(),
                entity.getStatus(),
                items
        );
    }

    public ItemDbEntity toItemDbEntity(ItemDomainEntity domain, SnackSaleDbEntity order) {
        if (domain == null) return null;

        ItemDbEntity entity = new ItemDbEntity();
        entity.setId(domain.getId() != null ? domain.getId() : UUID.randomUUID());
        entity.setSnackId(domain.getSnackId());
        entity.setSnackName(domain.getSnackName());
        entity.setQuantity(domain.getQuantity());
        entity.setUnitPrice(domain.getUnitPrice());
        entity.setDiscountPercentage(domain.getDiscountPercentage());
        entity.setUnitPriceTotal(domain.getUnitPriceTotal());
        entity.setOrder(order);
        entity.setPromotionId(domain.getPromotionId());

        return entity;
    }

    public ItemDomainEntity toItemDomain(ItemDbEntity entity) {
        if (entity == null) return null;

        UUID promotionId = null;
        if (entity.getOrder() != null && entity.getOrder().getItems() != null && !entity.getOrder().getItems().isEmpty()) {
            promotionId = entity.getOrder().getItems().getFirst().getPromotionId();
        }

        return new ItemDomainEntity(
                entity.getId(),
                entity.getOrder() != null ? entity.getOrder().getId() : null,
                entity.getSnackId(),
                entity.getSnackName(),
                entity.getQuantity(),
                entity.getUnitPrice(),
                promotionId,
                entity.getDiscountPercentage(),
                entity.getUnitPriceTotal()
        );
    }

    public List<ItemDomainEntity> toItemDomainList(List<ItemDbEntity> entities) {
        if (entities == null || entities.isEmpty()) return List.of();
        return entities.stream()
                .map(this::toItemDomain)
                .toList();
    }

    public List<ItemDbEntity> toItemDbList(List<ItemDomainEntity> domains, SnackSaleDbEntity order) {
        if (domains == null || domains.isEmpty()) return List.of();
        return domains.stream()
                .map(item -> toItemDbEntity(item, order))
                .toList();
    }
}
