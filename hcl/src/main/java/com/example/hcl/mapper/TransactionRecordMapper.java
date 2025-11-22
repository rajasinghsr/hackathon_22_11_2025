package com.example.hcl.mapper;

import com.example.hcl.vo.TransactionRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TransactionRecordMapper {

    TransactionRecordMapper INSTANCE = Mappers.getMapper(TransactionRecordMapper.class);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "debitWalletId", source = "debitWalletId")
    @Mapping(target = "creditWalletId", source = "creditWalletId")
    @Mapping(target = "productId", source = "productId")
    @Mapping(target = "transactionType", source = "transactionType")
    @Mapping(target = "date", source = "date")
    @Mapping(target = "amount", source = "amount")
    TransactionRecord toEntity(TransactionRecord dto);

    TransactionRecord toDto(TransactionRecord entity);
}
