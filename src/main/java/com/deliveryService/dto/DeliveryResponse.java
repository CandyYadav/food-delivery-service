package com.deliveryService.dto;

import com.deliveryService.enums.DeliveryStatus;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;

@Data
public class DeliveryResponse {
    @Id
    String id;

    long orderId;
    LocalDate deliveryTime;
    DeliveryStatus deliveryStatus;

    public void setOrderResponse(OrderResponse orderResponse) {

    }
}
