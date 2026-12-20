USE supply_chain_db;

-- 1. Customer (5 records)
INSERT INTO Customer (customer_name, email, phone, address) VALUES
                                                                ('Arun Kumar', 'arun@gmail.com', '9876543210', 'Chennai'),
                                                                ('Priya', 'priya@gmail.com', '9876543211', 'Coimbatore'),
                                                                ('Rahul', 'rahul@gmail.com', '9876543212', 'Madurai'),
                                                                ('Divya', 'divya@gmail.com', '9876543213', 'Trichy'),
                                                                ('Karthik', 'karthik@gmail.com', '9876543214', 'Salem');

-- 2. Carrier (5 records)
INSERT INTO Carrier (carrier_name, contact_number, fragile_certified) VALUES
                                                                          ('SafeExpress', '9000000001', TRUE),
                                                                          ('BlueDart', '9000000002', TRUE),
                                                                          ('DTDC', '9000000003', FALSE),
                                                                          ('Delhivery', '9000000004', FALSE),
                                                                          ('FedEx', '9000000005', TRUE);

-- 3. Hub (5 records)
INSERT INTO Hub (hub_name, location) VALUES
                                         ('Chennai Hub', 'Chennai'),
                                         ('Coimbatore Hub', 'Coimbatore'),
                                         ('Madurai Hub', 'Madurai'),
                                         ('Trichy Hub', 'Trichy'),
                                         ('Salem Hub', 'Salem');

-- 4. Orders (15 records)
INSERT INTO Orders (customer_id, order_date, weight, fragile) VALUES
                                                                  (1, '2026-12-15', 2.50, TRUE),
                                                                  (2, '2026-12-15', 5.00, FALSE),
                                                                  (3, '2026-12-16', 3.20, TRUE),
                                                                  (4, '2026-12-16', 7.50, FALSE),
                                                                  (5, '2026-12-16', 1.50, TRUE),
                                                                  (1, '2026-12-17', 4.00, FALSE),
                                                                  (2, '2026-12-17', 6.50, FALSE),
                                                                  (3, '2026-12-17', 2.00, TRUE),
                                                                  (4, '2026-12-18', 8.00, FALSE),
                                                                  (5, '2026-12-18', 3.50, TRUE),
                                                                  (1, '2026-12-18', 5.50, FALSE),
                                                                  (2, '2026-12-19', 1.00, TRUE),
                                                                  (3, '2026-12-19', 9.00, FALSE),
                                                                  (4, '2026-12-19', 2.80, FALSE),
                                                                  (5, '2026-12-20', 4.50, TRUE);

-- 5. Shipment (15 records)
INSERT INTO Shipment
(carrier_id, origin_hub_id, destination_hub_id,
 shipment_status, estimated_delivery, actual_delivery) VALUES
                                                           (1, 1, 2, 'Delivered', '2026-12-18 18:00:00', '2026-12-18 15:00:00'),
                                                           (3, 2, 3, 'Delivered', '2026-12-18 18:00:00', '2026-12-18 20:00:00'),
                                                           (2, 3, 4, 'InTransit', '2026-12-22 18:00:00', NULL),
                                                           (4, 4, 5, 'Created', '2026-12-23 18:00:00', NULL),
                                                           (1, 5, 1, 'OutForDelivery', '2026-12-20 18:00:00', NULL),
                                                           (3, 1, 3, 'Delivered', '2026-12-19 18:00:00', '2026-12-19 16:00:00'),
                                                           (4, 2, 4, 'InTransit', '2026-12-23 18:00:00', NULL),
                                                           (2, 3, 5, 'Delivered', '2026-12-19 18:00:00', '2026-12-19 17:00:00'),
                                                           (5, 4, 1, 'Created', '2026-12-24 18:00:00', NULL),
                                                           (1, 5, 2, 'Delivered', '2026-12-20 18:00:00', '2026-12-20 14:00:00'),
                                                           (3, 1, 4, 'InTransit', '2026-12-24 18:00:00', NULL),
                                                           (5, 2, 5, 'Created', '2026-12-25 18:00:00', NULL),
                                                           (4, 3, 1, 'Delivered', '2026-12-20 18:00:00', '2026-12-20 16:00:00'),
                                                           (2, 4, 2, 'InTransit', '2026-12-25 18:00:00', NULL),
                                                           (5, 5, 3, 'Created', '2026-12-26 18:00:00', NULL);

-- 6. Order Shipment (15 records)
INSERT INTO Order_Shipment (order_id, shipment_id) VALUES
                                                       (1, 1), (2, 2), (3, 3), (4, 4), (5, 5),
                                                       (6, 6), (7, 7), (8, 8), (9, 9), (10, 10),
                                                       (11, 11), (12, 12), (13, 13), (14, 14), (15, 15);

-- 7. Scan Event (15 records)
INSERT INTO Scan_Event
(shipment_id, hub_id, scan_status, remarks) VALUES
                                                (1, 1, 'Created', 'Shipment registered'),
                                                (2, 2, 'Created', 'Shipment registered'),
                                                (3, 3, 'Created', 'Shipment registered'),
                                                (4, 4, 'Created', 'Shipment registered'),
                                                (5, 5, 'Created', 'Shipment registered'),
                                                (6, 1, 'Created', 'Shipment registered'),
                                                (7, 2, 'Created', 'Shipment registered'),
                                                (8, 3, 'Created', 'Shipment registered'),
                                                (9, 4, 'Created', 'Shipment registered'),
                                                (10, 5, 'Created', 'Shipment registered'),
                                                (11, 1, 'Created', 'Shipment registered'),
                                                (12, 2, 'Created', 'Shipment registered'),
                                                (13, 3, 'Created', 'Shipment registered'),
                                                (14, 4, 'Created', 'Shipment registered'),
                                                (15, 5, 'Created', 'Shipment registered');

-- 8. Exception Case (3 records)
INSERT INTO Exception_Case
(shipment_id, exception_type, description, exception_status) VALUES
                                                                 (2, 'DELAY', 'Shipment delivered later than expected', 'OPEN'),
                                                                 (7, 'ROUTE_DELAY', 'Shipment delayed during transit', 'OPEN'),
                                                                 (11, 'WEATHER', 'Shipment affected by bad weather', 'RESOLVED');


SELECT COUNT(*) FROM Customer;
SELECT COUNT(*) FROM Carrier;
SELECT COUNT(*) FROM Hub;
SELECT COUNT(*) FROM Orders;
SELECT COUNT(*) FROM Shipment;
SELECT COUNT(*) FROM Order_Shipment;
SELECT COUNT(*) FROM Scan_Event;
SELECT COUNT(*) FROM Exception_Case;

SELECT * FROM Customer;
SELECT * FROM Carrier;
SELECT * FROM Hub;
SELECT * FROM Orders;
SELECT * FROM Shipment;
SELECT * FROM Order_Shipment;
SELECT * FROM Scan_Event;
SELECT * FROM Exception_Case;
SELECT * FROM Freight_Charge;

-- Addition sample record insertion

INSERT INTO Freight_Charge
(shipment_id, total_weight, charge_amount)
VALUES
    (1, 2.50, 100.00),
    (2, 5.00, 180.00),
    (3, 3.20, 130.00),
    (4, 7.50, 250.00),
    (5, 1.50, 80.00),
    (6, 4.00, 150.00),
    (7, 6.50, 220.00),
    (8, 2.00, 90.00),
    (9, 8.00, 280.00),
    (10, 3.50, 140.00),
    (11, 5.50, 200.00),
    (12, 1.00, 70.00),
    (13, 9.00, 300.00),
    (14, 2.80, 120.00),
    (15, 4.50, 170.00);
