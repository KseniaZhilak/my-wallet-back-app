package com.practicum.wallet.controller;

import com.practicum.wallet.dto.WalletCreateDto;
import com.practicum.wallet.dto.WalletDto;
import com.practicum.wallet.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallet")
    @ResponseStatus(HttpStatus.CREATED)
    public WalletDto createWallet(@RequestBody @Valid WalletCreateDto walletCreateDto) {
        return walletService.createWallet(walletCreateDto);
    }

    @GetMapping("/wallets/{id}")
    public WalletDto walletById(@PathVariable Long id) {
        return walletService.walletById(id);
    }
}