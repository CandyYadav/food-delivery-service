package com.deliveryService.dto;

import com.deliveryService.enums.DeliveryStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class DeliveryRequest {
    long orderId;
    LocalDate deliveryTime;
    DeliveryStatus deliveryStatus;
}
