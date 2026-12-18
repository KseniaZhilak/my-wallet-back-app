package com.practicum.wallet.mapping;

import com.practicum.wallet.dto.WalletCreateDto;
import com.practicum.wallet.dto.WalletDto;
import com.practicum.wallet.model.WalletEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WalletMapper {

    WalletDto toDto(WalletEntity entity);

    @Mapping(target = "id", ignore = true)
    WalletEntity toEntity(WalletCreateDto dto);

}
