package com.practicum.wallet.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.practicum.wallet.model.OperationType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WalletOperationRequestDto {

    @NotNull
    @JsonAlias("valletId")
    private UUID walletId;

    @NotNull
    OperationType operationType;

    @NotNull
    @Positive
    @Max(value = 1_000_000_000, message = "Сумма операции не может превышать 1 000 000 000")
    Long amount;
}
