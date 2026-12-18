package com.practicum.wallet.service;

import com.practicum.wallet.dto.WalletCreateDto;
import com.practicum.wallet.dto.WalletDto;
import com.practicum.wallet.exception.NotFoundException;
import com.practicum.wallet.mapping.WalletMapper;
import com.practicum.wallet.model.WalletEntity;
import com.practicum.wallet.repository.WalletRepository;
import org.springframework.stereotype.Service;

@Service
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;
    private final WalletMapper walletMapper;

    public WalletServiceImpl(WalletRepository walletRepository, WalletMapper walletMapper) {
        this.walletRepository = walletRepository;
        this.walletMapper = walletMapper;
    }

    @Override
    public WalletDto createWallet(WalletCreateDto walletCreateDto) {
        WalletEntity entity = walletMapper.toEntity(walletCreateDto);
        WalletEntity saved = walletRepository.save(entity);
        return walletMapper.toDto(saved);
    }

    @Override
    public WalletDto walletById(Long id) {
        WalletEntity entity = walletRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Кошелёк не найден"));
        return walletMapper.toDto(entity);
    }
}
