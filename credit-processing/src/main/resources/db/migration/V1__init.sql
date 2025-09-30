CREATE TABLE product_registry (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    client_id BIGINT,
    account_id BIGINT,
    product_id BIGINT,
    interest_rate DOUBLE,
    open_date TIMESTAMP,
    month_count BIGINT
);

CREATE TABLE payment_registry (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    product_registry_id BIGINT,
    payment_date TIMESTAMP,
    amount DOUBLE,
    interest_rate_amount DOUBLE,
    debt_amount DOUBLE,
    expired BOOLEAN,
    payment_expiration_date TIMESTAMP,
    CONSTRAINT fk_product_registry FOREIGN KEY (product_registry_id) REFERENCES product_registry(id)
);
