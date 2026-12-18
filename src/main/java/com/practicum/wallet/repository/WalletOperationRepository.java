package com.practicum.wallet.repository;

import com.practicum.wallet.model.WalletOperationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WalletOperationRepository extends JpaRepository<WalletOperationEntity, UUID> {

}
