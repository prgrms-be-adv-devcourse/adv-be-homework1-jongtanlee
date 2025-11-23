package com.example.homework.order.application;

import com.example.homework.order.application.dto.OrderInfo;
import com.example.homework.order.domain.OrderRepository;
import com.example.homework.order.domain.PurchaseOrder;
import com.example.homework.order.domain.PurchaseOrderStatus;
import com.example.homework.common.ResponseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    public ResponseEntity<OrderInfo> create(PurchaseOrder request) {
        request.setSellerId(UUID.randomUUID());
        request.setMemberId(UUID.randomUUID());
        request.setProductId(UUID.randomUUID());
        PurchaseOrder saved = orderRepository.save(request);
        return new ResponseEntity<>(HttpStatus.CREATED.value(), OrderInfo.from(saved), 1);
    }

    public ResponseEntity<List<OrderInfo>> findAll(Pageable pageable) {
        Page<PurchaseOrder> page = orderRepository.findAll(pageable);
        List<OrderInfo> infos = page.stream()
                .map(OrderInfo::from)
                .toList();
        return new ResponseEntity<>(HttpStatus.OK.value(), infos, page.getTotalElements());
    }

    public ResponseEntity<OrderInfo> statusChange(String id, PurchaseOrderStatus status) {
        Optional<PurchaseOrder> order = orderRepository.findById(UUID.fromString(id));
        if(order.isPresent()) {
            PurchaseOrder item = order.get();
            item.setStatus(status);
            PurchaseOrder updated = orderRepository.save(item);
            return new ResponseEntity<>(HttpStatus.OK.value(), OrderInfo.from(updated), 1);
        }else{
            throw new IllegalArgumentException("order not found id : " + id);
        }
    }
}
