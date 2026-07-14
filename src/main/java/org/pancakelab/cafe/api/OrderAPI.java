package org.pancakelab.cafe.api;

import org.pancakelab.cafe.api.dto.*;
import org.pancakelab.cafe.domain.order.Ingredient;

public interface OrderAPI {

    ApiResponse<MenuDTO> menu();

    ApiResponse<OrderDTO> create(UserDTO user, AddressDTO address);

    ApiResponse<OrderDTO> addPancake(OrderDTO order, PancakeDTO pancake, Integer quantity);

    ApiResponse<PancakeDTO> addIngredient(PancakeDTO pancake, IngredientDTO ingredient);

    ApiResponse<OrderDTO> confirm(OrderDTO order);

    ApiResponse<?> cancel(OrderDTO order);

    ApiResponse<OrderDTO.StatusDTO> getStatus(OrderDTO order);
}
