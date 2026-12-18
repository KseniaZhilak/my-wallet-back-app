package com.practicum.wallet.service;

import com.practicum.wallet.dto.WalletCreateDto;
import com.practicum.wallet.dto.WalletDto;
import com.practicum.wallet.dto.WalletOperationRequestDto;
import com.practicum.wallet.exception.InsufficientFundsException;
import com.practicum.wallet.exception.NotFoundException;
import com.practicum.wallet.mapping.WalletMapper;
import com.practicum.wallet.model.WalletEntity;
import com.practicum.wallet.model.WalletOperationEntity;
import com.practicum.wallet.repository.WalletOperationRepository;
import com.practicum.wallet.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;
    private final WalletOperationRepository operationRepository;
    private final WalletMapper walletMapper;

    public WalletServiceImpl(WalletRepository walletRepository, WalletOperationRepository operationRepository, WalletMapper walletMapper) {
        this.walletRepository = walletRepository;
        this.operationRepository = operationRepository;
        this.walletMapper = walletMapper;
    }

    @Transactional
    @Override
    public WalletDto createWallet(WalletCreateDto walletCreateDto) {
        WalletEntity entity = walletMapper.toEntity(walletCreateDto);
        WalletEntity saved = walletRepository.save(entity);
        return walletMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    @Override
    public WalletDto walletById(UUID id) {
        WalletEntity entity = walletRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Кошелёк не найден"));
        return walletMapper.toDto(entity);
    }

    @Transactional
    @Override
    public WalletDto walletOperation(WalletOperationRequestDto operationDto) {
        WalletEntity entity = walletRepository.findById(operationDto.getWalletId())
                .orElseThrow(() -> new NotFoundException("Кошелёк не найден"));
        int updated = switch (operationDto.getOperationType()) {
            case DEPOSIT -> walletRepository.deposit(entity.getId(), operationDto.getAmount());
            case WITHDRAW -> walletRepository.withdraw(entity.getId(), operationDto.getAmount());
        };
        if (updated == 0) {
            throw new InsufficientFundsException("Недостаточно средств");
        }
        WalletOperationEntity operationEntity = new WalletOperationEntity();
        operationEntity.setType(operationDto.getOperationType());
        operationEntity.setWallet(entity);
        operationEntity.setAmount(operationDto.getAmount());
        operationRepository.save(operationEntity);

        WalletEntity updatedWallet = walletRepository
                .findById(operationDto.getWalletId()).orElseThrow();
        return walletMapper.toDto(updatedWallet);
    }
}
