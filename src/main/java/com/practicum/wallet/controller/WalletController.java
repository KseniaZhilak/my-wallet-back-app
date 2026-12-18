package com.practicum.wallet.controller;

import com.practicum.wallet.dto.WalletCreateDto;
import com.practicum.wallet.dto.WalletDto;
import com.practicum.wallet.dto.WalletOperationRequestDto;
import com.practicum.wallet.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallets")
    @ResponseStatus(HttpStatus.CREATED)
    public WalletDto createWallet(@RequestBody @Valid WalletCreateDto walletCreateDto) {
        return walletService.createWallet(walletCreateDto);
    }

    @PostMapping("/wallet")
    public WalletDto walletOperation(@RequestBody @Valid WalletOperationRequestDto operationRequestDto) {
        return walletService.walletOperation(operationRequestDto);
    }

    @GetMapping("/wallets/{id}")
    public WalletDto walletById(@PathVariable UUID id) {
        return walletService.walletById(id);
    }
}