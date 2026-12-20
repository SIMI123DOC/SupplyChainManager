-- Delete the old database
DROP DATABASE IF EXISTS supply_chain_db;

-- Create a new database
CREATE DATABASE supply_chain_db;

-- Select the database
USE supply_chain_db;

-- Verify
SELECT DATABASE();


CREATE DATABASE IF NOT EXISTS supply_chain_db;

USE supply_chain_db;

-- 1. Customer Table
CREATE TABLE Customer (
                          customer_id INT PRIMARY KEY AUTO_INCREMENT,
                          customer_name VARCHAR(100) NOT NULL,
                          email VARCHAR(100) UNIQUE NOT NULL,
                          phone VARCHAR(15),
                          address VARCHAR(255)
);

-- 2. Carrier Table
CREATE TABLE Carrier (
                         carrier_id INT PRIMARY KEY AUTO_INCREMENT,
                         carrier_name VARCHAR(100) NOT NULL,
                         contact_number VARCHAR(15),
                         fragile_certified BOOLEAN DEFAULT FALSE
);

-- 3. Hub Table
CREATE TABLE Hub (
                     hub_id INT PRIMARY KEY AUTO_INCREMENT,
                     hub_name VARCHAR(100) NOT NULL,
                     location VARCHAR(150) NOT NULL
);

-- 4. Orders Table
CREATE TABLE Orders (
                        order_id INT PRIMARY KEY AUTO_INCREMENT,
                        customer_id INT NOT NULL,
                        order_date DATE NOT NULL,
                        weight DECIMAL(10,2) NOT NULL,
                        fragile BOOLEAN DEFAULT FALSE,
                        FOREIGN KEY (customer_id) REFERENCES Customer(customer_id)
);

-- 5. Shipment Table
CREATE TABLE Shipment (
                          shipment_id INT PRIMARY KEY AUTO_INCREMENT,
                          carrier_id INT NOT NULL,
                          origin_hub_id INT NOT NULL,
                          destination_hub_id INT NOT NULL,
                          shipment_status VARCHAR(30) DEFAULT 'Created',
                          created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                          estimated_delivery DATETIME NOT NULL,
                          actual_delivery DATETIME,
                          FOREIGN KEY (carrier_id) REFERENCES Carrier(carrier_id),
                          FOREIGN KEY (origin_hub_id) REFERENCES Hub(hub_id),
                          FOREIGN KEY (destination_hub_id) REFERENCES Hub(hub_id)
);

-- 6. Order Shipment Junction Table
CREATE TABLE Order_Shipment (
                                order_id INT NOT NULL,
                                shipment_id INT NOT NULL,
                                PRIMARY KEY (order_id, shipment_id),
                                FOREIGN KEY (order_id) REFERENCES Orders(order_id),
                                FOREIGN KEY (shipment_id) REFERENCES Shipment(shipment_id)
);

-- 7. Scan Event Table
CREATE TABLE Scan_Event (
                            scan_id INT PRIMARY KEY AUTO_INCREMENT,
                            shipment_id INT NOT NULL,
                            hub_id INT NOT NULL,
                            scan_status VARCHAR(30) NOT NULL,
                            scan_time DATETIME DEFAULT CURRENT_TIMESTAMP,
                            remarks VARCHAR(255),
                            FOREIGN KEY (shipment_id) REFERENCES Shipment(shipment_id),
                            FOREIGN KEY (hub_id) REFERENCES Hub(hub_id)
);

-- 8. Exception Case Table
CREATE TABLE Exception_Case (
                                exception_id INT PRIMARY KEY AUTO_INCREMENT,
                                shipment_id INT NOT NULL,
                                exception_type VARCHAR(100) NOT NULL,
                                description VARCHAR(255),
                                exception_status VARCHAR(30) DEFAULT 'OPEN',
                                created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                                resolved_at DATETIME,
                                FOREIGN KEY (shipment_id) REFERENCES Shipment(shipment_id)
);



-- constraints

ALTER TABLE Hub
    ADD CONSTRAINT uq_hub_name_location
        UNIQUE (hub_name, location);

ALTER TABLE Orders
    ADD CONSTRAINT chk_order_weight
        CHECK (weight > 0);


ALTER TABLE Shipment
    MODIFY shipment_status ENUM(
    'Created',
    'InTransit',
    'OutForDelivery',
    'Delivered'
    ) DEFAULT 'Created';


ALTER TABLE Exception_Case
    MODIFY exception_status ENUM(
    'OPEN',
    'RESOLVED'
    ) DEFAULT 'OPEN';


-- new table added

CREATE TABLE Freight_Charge (
                                charge_id INT PRIMARY KEY AUTO_INCREMENT,
                                shipment_id INT NOT NULL UNIQUE,
                                total_weight DECIMAL(10,2) NOT NULL,
                                charge_amount DECIMAL(10,2) NOT NULL,
                                calculated_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                                FOREIGN KEY (shipment_id) REFERENCES Shipment(shipment_id)
);


-- Additional constraints

ALTER TABLE Freight_Charge
    ADD CONSTRAINT chk_total_weight
        CHECK (total_weight > 0);

ALTER TABLE Freight_Charge
    ADD CONSTRAINT chk_charge_amount
        CHECK (charge_amount >= 0);

-- To check zero or negative weights

ALTER TABLE Orders
    ADD CONSTRAINT chk_order_weight
        CHECK (weight > 0);

