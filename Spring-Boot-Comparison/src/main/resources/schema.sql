CREATE TABLE IF NOT EXISTS expense (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    description VARCHAR(255)   NOT NULL,
    amount      DECIMAL(10, 2) NOT NULL,
    category    VARCHAR(20)    NOT NULL,
    date        DATE           NOT NULL
);
