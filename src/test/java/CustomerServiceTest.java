
import com.hexaware.model.Customer;
import com.hexaware.service.impl.CustomerServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    private CustomerServiceImpl customerService;

    @BeforeEach
    void setUp() {
        customerService = new CustomerServiceImpl();
    }

    @Test
    void testAddCustomerWithValidDetails() {

        String uniqueEmail = "test" + System.nanoTime() + "@example.com";

        Customer customer = new Customer(
                0,
                "Test Customer",
                uniqueEmail,
                "9876543210",
                "Chennai"
        );

        assertDoesNotThrow(() -> customerService.addCustomer(customer));
    }


    @Test
    void testAddCustomerWithNullCustomer() {

        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.addCustomer(null)
        );
    }

    @Test
    void testAddCustomerWithEmptyName() {

        Customer customer = new Customer(
                0,
                "",
                "emptyname@example.com",
                "9876543210",
                "Chennai"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.addCustomer(customer)
        );
    }

    @Test
    void testAddCustomerWithEmptyEmail() {

        Customer customer = new Customer(
                0,
                "Test Customer",
                "",
                "9876543210",
                "Chennai"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.addCustomer(customer)
        );
    }

    @Test
    void testGetCustomerWithInvalidId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.getCustomerById(0)
        );
    }
}
