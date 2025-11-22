package com.example.hcl.mapper;

import com.example.hcl.vo.WalletFeeRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface WalletFeeRecordMapper {

    WalletFeeRecordMapper INSTANCE = Mappers.getMapper(WalletFeeRecordMapper.class);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "amount", source = "amount")
    @Mapping(target = "date", source = "date")
    @Mapping(target = "merchantId", source = "merchantId")
    WalletFeeRecord toEntity(WalletFeeRecord dto);

    WalletFeeRecord toDto(WalletFeeRecord entity);
}
