--liquibase formatted sql

--changeset Ksenia:002-wallet-operation
CREATE TABLE wallet_operation (
    id         UUID PRIMARY KEY,
    wallet_id  UUID NOT NULL REFERENCES wallet (id),
    type       VARCHAR(20) NOT NULL,
    amount     BIGINT NOT NULL CHECK ( amount > 0 ),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX idx_wallet_operation_wallet_id ON wallet_operation (wallet_id);
--rollback DROP TABLE wallet_operation;