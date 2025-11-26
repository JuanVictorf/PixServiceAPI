CREATE TABLE
  webhook_event (
    event_id character varying(255) NOT NULL,
    end_to_end_id character varying(255) NULL,
    event_type character varying(255) NULL,
    occurred_at timestamp(6)
    with
      time zone NULL
  );

ALTER TABLE
  webhook_event
ADD
  CONSTRAINT webhook_event_pkey PRIMARY KEY (event_id)