CREATE TABLE
  idempotency_record (
    idempotency_key character varying(255) NOT NULL,
    created_at timestamp(6)
    with
      time zone NULL,
      response_hash character varying(255) NULL,
      status character varying(255) NULL
  );

ALTER TABLE
  idempotency_record
ADD
  CONSTRAINT idempotency_record_pkey PRIMARY KEY (idempotency_key)