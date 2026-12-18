package com.practicum.wallet.service;

import com.practicum.wallet.dto.WalletCreateDto;
import com.practicum.wallet.dto.WalletDto;
import com.practicum.wallet.dto.WalletOperationRequestDto;

import java.util.UUID;

public interface WalletService {

    WalletDto createWallet(WalletCreateDto walletCreateDto);

    WalletDto walletById(UUID id);

    WalletDto walletOperation(WalletOperationRequestDto operationRequestDto);
}
