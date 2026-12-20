
import com.hexaware.model.Shipment;
import com.hexaware.service.impl.ShipmentServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class ShipmentServiceTest {

    private ShipmentServiceImpl shipmentService;

    @BeforeEach
    void setUp() {
        shipmentService = new ShipmentServiceImpl();
    }

    @Test
    void testCreateShipmentWithNullShipment() {

        assertThrows(
                IllegalArgumentException.class,
                () -> shipmentService.createShipment(null, Collections.singletonList(1))
        );
    }

    @Test
    void testCreateShipmentWithNullOrderList() {

        Shipment shipment = new Shipment();

        assertThrows(
                IllegalArgumentException.class,
                () -> shipmentService.createShipment(shipment, null)
        );
    }

    @Test
    void testCreateShipmentWithEmptyOrderList() {

        Shipment shipment = new Shipment();

        assertThrows(
                IllegalArgumentException.class,
                () -> shipmentService.createShipment(shipment, Collections.emptyList())
        );
    }
}
