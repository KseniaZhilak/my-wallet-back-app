package com.practicum.wallet.service;

import com.practicum.wallet.dto.WalletCreateDto;
import com.practicum.wallet.dto.WalletDto;
import com.practicum.wallet.exception.NotFoundException;
import com.practicum.wallet.mapping.WalletMapper;
import com.practicum.wallet.model.WalletEntity;
import com.practicum.wallet.repository.WalletRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WalletServiceImplTest {

    @Mock
    private WalletRepository walletRepository;
    @Mock
    private WalletMapper walletMapper;

    @InjectMocks
    private WalletServiceImpl service;

    private static final UUID WALLET_ID = UUID.randomUUID();

    @Test
    void createWalletTest_success() {
        WalletCreateDto walletCreateDto = new WalletCreateDto(1000L);
        WalletEntity entity = new WalletEntity(WALLET_ID, 1000L);
        WalletDto dto = new WalletDto(WALLET_ID, 1000L);

        when(walletMapper.toEntity(walletCreateDto)).thenReturn(entity);
        when(walletRepository.save(entity)).thenReturn(entity);
        when(walletMapper.toDto(entity)).thenReturn(dto);

        WalletDto wallet = service.createWallet(walletCreateDto);

        Assertions.assertEquals(1000L, wallet.getBalance());
        assertSame(dto, wallet);
    }

    @Test
    void walletById_found() {
        WalletEntity entity = new WalletEntity(WALLET_ID, 1000L);
        WalletDto dto = new WalletDto(WALLET_ID, 1000L);

        when(walletRepository.findById(WALLET_ID)).thenReturn(Optional.of(entity));
        when(walletMapper.toDto(entity)).thenReturn(dto);

        WalletDto walletDto = service.walletById(WALLET_ID);

        assertAll(
                () -> assertEquals(dto.getBalance(), walletDto.getBalance()),
                () -> assertEquals(dto.getId(), walletDto.getId())
        );
    }

    @Test
    void walletById_not_found() {
        when(walletRepository.findById(WALLET_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.walletById(WALLET_ID));

        verifyNoInteractions(walletMapper);
    }
}