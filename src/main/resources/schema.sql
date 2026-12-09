CREATE TABLE IF NOT EXISTS quantity_measurements (
    id VARCHAR(36) PRIMARY KEY,
    operation VARCHAR(50) NOT NULL,
    operand1_value DOUBLE NOT NULL,
    first_unit VARCHAR(50) NOT NULL,
    operand2_value DOUBLE NOT NULL,
    second_unit VARCHAR(50) NOT NULL,
    result_value DOUBLE NOT NULL,
    result_unit VARCHAR(50) NOT NULL,
    created_at DATETIME(6) NOT NULL,
    INDEX idx_quantity_measurements_created_at (created_at),
    INDEX idx_quantity_measurements_operation (operation)
);
