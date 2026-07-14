package org.pancakelab.cafe.api;

import org.pancakelab.cafe.api.dto.DeliveryDTO;
import org.pancakelab.cafe.api.dto.UserDTO;

public interface DeliveryAPI {

    ApiResponse<DeliveryDTO> nextDelivery(UserDTO courier);

    ApiResponse<?> start(DeliveryDTO delivery);

    ApiResponse<?> complete(DeliveryDTO delivery);
}
