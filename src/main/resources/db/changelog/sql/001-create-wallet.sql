--liquibase formatted sql

--changeset Ksenia:001-create-wallet
CREATE TABLE wallet(
   id      UUID PRIMARY KEY,
   balance BIGINT NOT NULL DEFAULT 0
);
--rollback DROP TABLE wallet;