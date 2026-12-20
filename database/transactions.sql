
USE supply_chain_db;

-- Example: Insert a shipment and link an order
START TRANSACTION;

INSERT INTO Shipment
(carrier_id, origin_hub_id, destination_hub_id,
 shipment_status, estimated_delivery)
VALUES
    (1, 1, 2, 'Created', DATE_ADD(NOW(), INTERVAL 3 DAY));

SET @new_shipment_id = LAST_INSERT_ID();

INSERT INTO Order_Shipment (order_id, shipment_id)
VALUES (1, @new_shipment_id);

-- Save both operations
COMMIT;

-- Verify the transaction
SELECT * FROM Shipment
WHERE shipment_id = @new_shipment_id;

SELECT * FROM Order_Shipment
WHERE shipment_id = @new_shipment_id;
