package org.pancakelab.cafe.dao;

import java.util.List;
import java.util.Optional;

import org.pancakelab.cafe.domain.order.Pancake;

/**
 * TODO: Document this class.
 */
public interface PancakeDAO {

    List<Pancake> getPancakes();

    Optional<Pancake> findById(Long id);
}
