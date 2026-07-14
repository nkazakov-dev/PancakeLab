package org.pancakelab.cafe.api.dto;

public record DeliveryDTO(Long id, AddressDTO address, Long orderId) {
}
