package org.pancakelab.cafe.api.dto;

import java.util.List;

public record OrderDTO(Long id, AddressDTO address, List<DetailDTO> details, StatusDTO status) {

    public record DetailDTO(PancakeDTO pancake, Integer quantity){}

    public enum StatusDTO{
        DRAFT,
        CONFIRMED,
        COOKING,
        READY,
        DELIVERING,
        COMPLETED
    }
}
