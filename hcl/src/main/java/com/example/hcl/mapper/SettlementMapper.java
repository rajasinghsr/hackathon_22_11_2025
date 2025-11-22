package com.example.hcl.mapper;

import com.example.hcl.vo.Settlement;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SettlementMapper {

    SettlementMapper INSTANCE = Mappers.getMapper(SettlementMapper.class);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "transactionId", source = "transactionId")
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "merchantId", source = "merchantId")
    @Mapping(target = "amount", source = "amount")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "date", source = "date")
    Settlement toEntity(Settlement dto);

    Settlement toDto(Settlement entity);
}
