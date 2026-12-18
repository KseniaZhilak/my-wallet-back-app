package com.practicum.wallet.service;

import com.practicum.wallet.dto.WalletCreateDto;
import com.practicum.wallet.dto.WalletDto;

public interface WalletService {

    WalletDto createWallet(WalletCreateDto walletCreateDto);

    WalletDto walletById(Long id);
}
