package org.btg.domain.ports.out;

import org.btg.domain.models.Fund;
import java.util.List;
import java.util.Optional;

public interface FundRepository {
    Optional<Fund> findById(String id);
    List<Fund> findAll();
    Fund save(Fund fund);
}
