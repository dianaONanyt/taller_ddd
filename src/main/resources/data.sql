-- data.sql
-- Sample data for testing with new attributes

INSERT INTO customers (id, first_name, last_name, email, address, phone) VALUES
('cust-001', 'John', 'Doe', 'john.doe@example.com', '123 Main St, Springfield', '+1234567890'),
('cust-002', 'Jane', 'Smith', 'jane.smith@example.com', '456 Elm St, Springfield', '+0987654321');


INSERT INTO products (id, name, description, price, currency, stock_quantity) VALUES 
('prod-001', 'Laptop', 'High-performance laptop', 999.99, 'USD', 10),
('prod-002', 'Mouse', 'Wireless mouse', 29.99, 'USD', 50),
('prod-003', 'Keyboard', 'Mechanical keyboard', 149.99, 'USD', 25);