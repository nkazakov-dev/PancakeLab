package org.pancakelab.cafe.converter.chef;

import java.util.List;

import org.pancakelab.cafe.api.dto.CookOrderDTO;
import org.pancakelab.cafe.api.dto.OrderDTO;
import org.pancakelab.cafe.api.dto.OrderDTO.DetailDTO;
import org.pancakelab.cafe.api.dto.PancakeDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Pancake;

/**
 * TODO: Document this class.
 */
public class OrderToCookOrderDTO implements Converter<Order, CookOrderDTO> {

    private final Converter<Pancake, PancakeDTO> pancakeConverter;

    public OrderToCookOrderDTO(final Converter<Pancake, PancakeDTO> pancakeConverter) {
        this.pancakeConverter = pancakeConverter;
    }

    @Override
    public CookOrderDTO convert(Order original) {
        final List<DetailDTO> details = original.getDetails() == null ? List.of()
                : original.getDetails().stream()
                .map(detail -> new OrderDTO.DetailDTO(
                        pancakeConverter.convert(detail.getPancake()), detail.getQuantity()))
                .toList();
        final OrderDTO.StatusDTO status = original.getStatus() == null ? null
                : OrderDTO.StatusDTO.valueOf(original.getStatus().name());
        return new CookOrderDTO(original.getId(), details, status);
    }
}
