
USE supply_chain_db;

-- View: Shipment tracking details
CREATE OR REPLACE VIEW Shipment_Tracking_View AS
SELECT
    s.shipment_id,
    o.order_id,
    c.customer_name,
    cr.carrier_name,
    h1.hub_name AS origin_hub,
    h2.hub_name AS destination_hub,
    s.shipment_status,
    s.created_at,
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
              ON s.carrier_id = cr.carrier_id
         JOIN Hub h1
              ON s.origin_hub_id = h1.hub_id
         JOIN Hub h2
              ON s.destination_hub_id = h2.hub_id;

-- Display view records
SELECT * FROM Shipment_Tracking_View;
