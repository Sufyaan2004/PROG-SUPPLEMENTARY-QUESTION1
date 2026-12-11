import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GardenServiceTest {

    // Setup the same data used in main for testing
    String[] months = {"JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE"};
    int[] customers = {90, 15, 50, 25, 55, 91};
    GardenService service = new GardenService(months, customers);

    @Test
    public void GetTotalCustomers_ReturnsCorrectValue() {
        // Total is 326
        assertEquals(326, service.GetTotalCustomers());
    }

    @Test
    public void GetMostCustomersByMonth_ReturnsCorrectValue() {
        // June has 91, which is the highest
        assertEquals("JUNE", service.GetMostCustomersByMonth());
    }
}