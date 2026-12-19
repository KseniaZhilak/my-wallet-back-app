package com.practicum.wallet.service;

import com.practicum.wallet.dto.WalletCreateDto;
import com.practicum.wallet.dto.WalletDto;
import com.practicum.wallet.dto.WalletOperationRequestDto;
import com.practicum.wallet.exception.InsufficientFundsException;
import com.practicum.wallet.exception.NotFoundException;
import com.practicum.wallet.mapping.WalletMapper;
import com.practicum.wallet.model.OperationType;
import com.practicum.wallet.model.WalletEntity;
import com.practicum.wallet.model.WalletOperationEntity;
import com.practicum.wallet.repository.WalletOperationRepository;
import com.practicum.wallet.repository.WalletRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WalletServiceImplTest {

    @Mock
    private WalletRepository walletRepository;
    @Mock
    private WalletOperationRepository operationRepository;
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

    @Test
    void walletOperation_deposit_success() {
        WalletOperationRequestDto request = new WalletOperationRequestDto(WALLET_ID, OperationType.DEPOSIT, 500L);
        WalletEntity before = new WalletEntity(WALLET_ID, 1000L);
        WalletEntity after = new WalletEntity(WALLET_ID, 1500L);
        WalletDto dto = new WalletDto(WALLET_ID, 1500L);

        when(walletRepository.findById(WALLET_ID)).thenReturn(Optional.of(before), Optional.of(after));
        when(walletRepository.deposit(WALLET_ID, 500L)).thenReturn(1);
        when(walletMapper.toDto(after)).thenReturn(dto);

        WalletDto result = service.walletOperation(request);

        assertEquals(1500L, result.getBalance());
        verify(walletRepository, never()).withdraw(any(), anyLong());

        ArgumentCaptor<WalletOperationEntity> captor = ArgumentCaptor.forClass(WalletOperationEntity.class);
        verify(operationRepository).save(captor.capture());
        WalletOperationEntity saved = captor.getValue();
        assertAll(
                () -> assertEquals(OperationType.DEPOSIT, saved.getType()),
                () -> assertEquals(500L, saved.getAmount()),
                () -> assertEquals(WALLET_ID, saved.getWallet().getId())
        );
    }

    @Test
    void walletOperation_withdraw_success() {
        WalletOperationRequestDto request = new WalletOperationRequestDto(WALLET_ID, OperationType.WITHDRAW, 300L);
        WalletEntity before = new WalletEntity(WALLET_ID, 1000L);
        WalletEntity after = new WalletEntity(WALLET_ID, 700L);
        WalletDto dto = new WalletDto(WALLET_ID, 700L);

        when(walletRepository.findById(WALLET_ID)).thenReturn(Optional.of(before), Optional.of(after));
        when(walletRepository.withdraw(WALLET_ID, 300L)).thenReturn(1);
        when(walletMapper.toDto(after)).thenReturn(dto);

        WalletDto result = service.walletOperation(request);

        assertEquals(700L, result.getBalance());
        verify(walletRepository, never()).deposit(any(), anyLong());
        verify(operationRepository).save(any(WalletOperationEntity.class));
    }

    @Test
    void walletOperation_withdraw_insufficientFunds() {
        WalletOperationRequestDto request = new WalletOperationRequestDto(WALLET_ID, OperationType.WITHDRAW, 5000L);
        WalletEntity wallet = new WalletEntity(WALLET_ID, 1000L);

        when(walletRepository.findById(WALLET_ID)).thenReturn(Optional.of(wallet));
        when(walletRepository.withdraw(WALLET_ID, 5000L)).thenReturn(0);

        assertThrows(InsufficientFundsException.class, () -> service.walletOperation(request));

        verifyNoInteractions(operationRepository, walletMapper);
    }

    @Test
    void walletOperation_walletNotFound() {
        WalletOperationRequestDto request = new WalletOperationRequestDto(WALLET_ID, OperationType.DEPOSIT, 500L);

        when(walletRepository.findById(WALLET_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.walletOperation(request));

        verify(walletRepository, never()).deposit(any(), anyLong());
        verify(walletRepository, never()).withdraw(any(), anyLong());
        verifyNoInteractions(operationRepository, walletMapper);
    }
}