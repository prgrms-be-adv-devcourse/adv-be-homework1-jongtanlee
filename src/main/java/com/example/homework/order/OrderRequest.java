package com.example.homework.order;

public record OrderRequest(
        String productId,
        String memberId
) {
    /*public OrderCommand toCommand() {
        UUID product = productId != null ? UUID.fromString(productId) : null;
        UUID member = memberId != null ? UUID.fromString(memberId) : null;
        return new OrderCommand(product, member);
    }*/
}
