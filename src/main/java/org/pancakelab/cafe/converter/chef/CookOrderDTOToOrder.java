package org.pancakelab.cafe.converter.chef;

import java.util.ArrayList;
import java.util.List;

import org.pancakelab.cafe.api.dto.CookOrderDTO;
import org.pancakelab.cafe.api.dto.PancakeDTO;
import org.pancakelab.cafe.converter.Converter;
import org.pancakelab.cafe.domain.order.Order;
import org.pancakelab.cafe.domain.order.Order.Detail;
import org.pancakelab.cafe.domain.order.Pancake;

/**
 * TODO: Document this class.
 */
public class CookOrderDTOToOrder implements Converter<CookOrderDTO, Order> {

    private final Converter<PancakeDTO, Pancake> pancakeConverter;

    public CookOrderDTOToOrder(final Converter<PancakeDTO, Pancake> pancakeConverter) {
        this.pancakeConverter = pancakeConverter;
    }
    @Override
    public Order convert(final CookOrderDTO original) {
        final Order order = new Order();
        order.setId(original.id());

        final List<Detail> details = new ArrayList<>();
        if (original.details() != null) {
            original.details().forEach(detailDTO -> {
                final Order.Detail detail = new Order.Detail();
                detail.setPancake(pancakeConverter.convert(detailDTO.pancake()));
                detail.setQuantity(detailDTO.quantity());
                details.add(detail);
            });
        }
        order.setDetails(details);

        if (original.status() != null) {
            order.setStatus(Order.Status.valueOf(original.status().name()));
        }
        return order;
    }
}
