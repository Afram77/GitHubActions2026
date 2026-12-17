package Car;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestCar {
    @Test
    public void setAndGetRegistrationNumber() {

        Car car = new Car();

        car.setRegistrationNumber("XYZ789");
        assertEquals("xyz789", car.getRegistrationNumber());
        // Jag tänkar att skapa en ny test
    }

}
