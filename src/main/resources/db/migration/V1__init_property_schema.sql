CREATE TABLE property
(
    id               UUID NOT NULL,
    title            VARCHAR(255),
    description      VARCHAR(255),
    fixed_price      INTEGER,
    owner_id         VARCHAR(255),
    city             VARCHAR(255),
    zip_code         VARCHAR(255),
    street_name      VARCHAR(255),
    street_number    VARCHAR(255),
    apartment_number VARCHAR(255),
    CONSTRAINT pk_property PRIMARY KEY (id)
);