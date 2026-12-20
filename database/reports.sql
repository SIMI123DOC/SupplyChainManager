
USE supply_chain_db;

-- R1: On-time delivery percentage per carrier
SELECT
    c.carrier_id,
    c.carrier_name,
    COUNT(s.shipment_id) AS total_deliveries,
    SUM(
            CASE
                WHEN s.actual_delivery <= s.estimated_delivery THEN 1
                ELSE 0
                END
    ) AS on_time_deliveries,
    ROUND(
            SUM(
                    CASE
                        WHEN s.actual_delivery <= s.estimated_delivery THEN 1
                        ELSE 0
                        END
            ) * 100.0 / COUNT(s.shipment_id),
            2
    ) AS on_time_percentage
FROM Carrier c
         JOIN Shipment s ON c.carrier_id = s.carrier_id
WHERE s.actual_delivery IS NOT NULL
GROUP BY c.carrier_id, c.carrier_name;


-- R2: Average transit time per route in hours
SELECT
    origin.hub_name AS origin_hub,
    destination.hub_name AS destination_hub,
    ROUND(
            AVG(TIMESTAMPDIFF(
                HOUR,
                    s.created_at,
                    s.actual_delivery
                )),
            2
    ) AS average_transit_hours
FROM Shipment s
         JOIN Hub origin ON s.origin_hub_id = origin.hub_id
         JOIN Hub destination ON s.destination_hub_id = destination.hub_id
WHERE s.actual_delivery IS NOT NULL
GROUP BY origin.hub_id, origin.hub_name,
         destination.hub_id, destination.hub_name;


-- R3: Exception cases by type
SELECT
    exception_type,
    COUNT(*) AS total_exceptions,
    SUM(CASE WHEN exception_status = 'OPEN' THEN 1 ELSE 0 END) AS open_exceptions,
    SUM(CASE WHEN exception_status = 'RESOLVED' THEN 1 ELSE 0 END) AS resolved_exceptions
FROM Exception_Case
GROUP BY exception_type;
