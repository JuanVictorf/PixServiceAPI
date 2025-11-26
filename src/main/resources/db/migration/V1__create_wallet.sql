CREATE TABLE
  wallet (
    id character varying(255) NOT NULL,
    balance numeric(38, 2) NULL
  );

ALTER TABLE
  wallet
ADD
  CONSTRAINT wallet_pkey PRIMARY KEY (id)