package org.pancakelab.cafe.api.dto;

import java.util.List;

public record CookOrderDTO(Long id, List<OrderDTO.DetailDTO> details, OrderDTO.StatusDTO status) {
}
