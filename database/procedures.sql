USE supply_chain_db;


DROP PROCEDURE IF EXISTS GetAllShipments;

DROP PROCEDURE IF EXISTS GetFreightCharges;


USE supply_chain_db;

DROP PROCEDURE IF EXISTS GetAllShipments;
DROP PROCEDURE IF EXISTS GetFreightCharges;

DELIMITER //

-- Procedure 1: Get All Shipment Details
CREATE PROCEDURE GetAllShipments()
BEGIN
SELECT
    s.shipment_id,
    c.customer_name,
    cr.carrier_name,
    s.shipment_status,
    s.estimated_delivery,
    s.actual_delivery
FROM Shipment s
         JOIN Order_Shipment os
              ON s.shipment_id = os.shipment_id
         JOIN Orders o
              ON os.order_id = o.order_id
         JOIN Customer c
              ON o.customer_id = c.customer_id
         JOIN Carrier cr
              ON s.carrier_id = cr.carrier_id;
END //


-- Procedure 2: Get Freight Charge Details
CREATE PROCEDURE GetFreightCharges()
BEGIN
SELECT
    fc.charge_id,
    fc.shipment_id,
    fc.total_weight,
    fc.charge_amount,
    fc.calculated_at
FROM Freight_Charge fc;
END //

DELIMITER ;

CALL GetAllShipments();

CALL GetFreightCharges();