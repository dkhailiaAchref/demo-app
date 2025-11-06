-- Create a sample table
CREATE TABLE IF NOT EXISTS sample_entity (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert some sample data
INSERT INTO sample_entity (name) VALUES ('Sample 1');
INSERT INTO sample_entity (name) VALUES ('Sample 2');
