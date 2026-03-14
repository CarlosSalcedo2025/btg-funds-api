package org.btg.infrastructure.adapters;

import org.btg.domain.models.Fund;
import org.btg.domain.ports.out.FundRepository;
import org.btg.infrastructure.entities.FundEntity;
import org.btg.infrastructure.repositories.MongoFundRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class MongoFundRepositoryAdapter implements FundRepository {

    private final MongoFundRepository mongoRepository;

    public MongoFundRepositoryAdapter(MongoFundRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public Optional<Fund> findById(String id) {
        return mongoRepository.findById(id).map(this::toModel);
    }

    @Override
    public List<Fund> findAll() {
        return mongoRepository.findAll().stream().map(this::toModel).collect(Collectors.toList());
    }

    @Override
    public Fund save(Fund fund) {
        FundEntity entity = toEntity(fund);
        return toModel(mongoRepository.save(entity));
    }

    private Fund toModel(FundEntity entity) {
        return Fund.builder()
                .id(entity.getId())
                .name(entity.getName())
                .category(entity.getCategory())
                .minimumAmount(entity.getMinimumAmount())
                .build();
    }

    private FundEntity toEntity(Fund fund) {
        return FundEntity.builder()
                .id(fund.getId())
                .name(fund.getName())
                .category(fund.getCategory())
                .minimumAmount(fund.getMinimumAmount())
                .build();
    }
}
