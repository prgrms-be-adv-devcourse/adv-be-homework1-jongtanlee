package com.example.homework.order.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Schema(description = "주문 정보 테이블")
@Entity
@Table(name = "\"purchase_order\"", schema = "public")
@Getter
@Setter
public class PurchaseOrder {

    @Schema(description = "ID")
    @Id
    private UUID id;

    @Schema(description = "상품 ID")
    @Column(name = "product_id", nullable = false)
    private UUID productId;

    @Schema(description = "판매자 ID")
    @Column(name = "seller_id", nullable = false)
    private UUID sellerId;

    @Schema(description = "구매자 ID")
    @Column(name = "member_id", nullable = false)
    private UUID memberId;

    @Schema(description = "수량")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Schema(description = "주문상태")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PurchaseOrderStatus status;

    @Schema(description = "생성일시")
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Schema(description = "수정일시")
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;


    public void markPaid() {
        this.status = PurchaseOrderStatus.PAID;
    }

    @PrePersist
    public void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        if (id == null) {
            id = UUID.randomUUID();
        }
        createdAt = now;
        updatedAt = now;
        if (status == null) {
            status = PurchaseOrderStatus.CREATED;
        }
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
