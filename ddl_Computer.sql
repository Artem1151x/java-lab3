CREATE TABLE Computer
(
    id              INT AUTO_INCREMENT NOT NULL,
    computer_model  VARCHAR(255)       NULL,
    cpu_model       VARCHAR(255)       NULL,
    gpu_model       VARCHAR(255)       NULL,
    memory_capacity INT                NULL,
    psu_rating      INT                NULL,
    price           INT                NULL,
    CONSTRAINT pk_computer PRIMARY KEY (id)
);