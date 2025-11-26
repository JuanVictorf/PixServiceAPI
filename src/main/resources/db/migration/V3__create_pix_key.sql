CREATE TABLE
  pix_key (
    id character varying(255) NOT NULL,
    key character varying(255) NOT NULL,
    type
      character varying(255) NULL,
      wallet_id character varying(255) NOT NULL
  );

ALTER TABLE
  pix_key
ADD
  CONSTRAINT pix_key_pkey PRIMARY KEY (id)