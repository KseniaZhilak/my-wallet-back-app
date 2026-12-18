package com.practicum.wallet.repository;

import com.practicum.wallet.model.WalletEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface WalletRepository extends JpaRepository<WalletEntity, UUID> {

    @Modifying(clearAutomatically = true)
    @Query("UPDATE WalletEntity w SET w.balance = w.balance + :amount WHERE w.id = :id")
    int deposit(@Param("id") UUID id, @Param("amount") Long amount);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE WalletEntity w SET w.balance = w.balance - :amount WHERE w.id = :id " +
            "AND w.balance >= :amount")
    int withdraw(@Param("id") UUID id, @Param("amount") Long amount);

}
