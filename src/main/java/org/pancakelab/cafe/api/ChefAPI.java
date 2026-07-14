package org.pancakelab.cafe.api;

import org.pancakelab.cafe.api.dto.CookOrderDTO;

public interface ChefAPI {

    ApiResponse<CookOrderDTO> nextOrder();

    ApiResponse<?> start(CookOrderDTO cookOrder);

    ApiResponse<?> complete(CookOrderDTO cookOrder);
}
