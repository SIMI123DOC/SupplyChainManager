
import com.hexaware.model.Order;
import com.hexaware.service.impl.OrderServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderServiceImpl orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderServiceImpl();
    }

    @Test
    void testAddOrderWithNullOrder() {
        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.addOrder(null)
        );
    }

    @Test
    void testAddOrderWithInvalidCustomerId() {
        Order order = new Order(
                0, 0, LocalDate.now(), 5.0, false
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.addOrder(order)
        );
    }

    @Test
    void testAddOrderWithInvalidWeight() {
        Order order = new Order(
                0, 1, LocalDate.now(), 0, false
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.addOrder(order)
        );
    }

    @Test
    void testAddOrderWithNullDate() {
        Order order = new Order(
                0, 1, null, 5.0, false
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.addOrder(order)
        );
    }

    @Test
    void testAddOrderWithValidDetails() {
        Order order = new Order(
                0, 1, LocalDate.now(), 5.0, false
        );

        assertDoesNotThrow(
                () -> orderService.addOrder(order)
        );
    }


    @Test
    void testAddOrderWithNegativeCustomerId() {

        Order order = new Order(
                0, -1, LocalDate.now(), 5.0, false
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.addOrder(order)
        );
    }

    @Test
    void testAddOrderWithNegativeWeight() {

        Order order = new Order(
                0, 1, LocalDate.now(), -5.0, false
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> orderService.addOrder(order)
        );
    }

}
