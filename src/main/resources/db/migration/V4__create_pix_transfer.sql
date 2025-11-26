CREATE TABLE
  pix_transfer (
    id character varying(255) NOT NULL,
    amount numeric(38, 2) NULL,
    from_wallet_id character varying(255) NULL,
    "timestamp" timestamp(6)
    with
      time zone NULL,
      to_wallet_id character varying(255) NULL,
      end_to_end_id character varying(255) NULL,
      status character varying(255) NULL
  );

ALTER TABLE
  pix_transfer
ADD
  CONSTRAINT pix_transfer_pkey PRIMARY KEY (id)