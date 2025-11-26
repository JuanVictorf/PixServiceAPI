CREATE TABLE
  ledger_entry (
    id character varying(255) NOT NULL,
    amount numeric(38, 2) NULL,
    "timestamp" timestamp(6)
    with
      time zone NULL,
    type
      character varying(255) NULL,
      wallet_id character varying(255) NULL
  );

ALTER TABLE
  ledger_entry
ADD
  CONSTRAINT ledger_entry_pkey PRIMARY KEY (id)