package Car;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestCar {
    @Test
    public void setAndGetRegistrationNumber() {

        Car car = new Car();

        car.setRegistrationNumber("XYZ789");
        assertEquals("XYZ789", car.getRegistrationNumber());
        //Hello World
    }

    @Test
    public void registrationNumberHasSixCharacters() {
        Car car = new Car();

        car.setRegistrationNumber("XYZ789");

        assertEquals(6, car.getRegistrationNumber().length());
    }

}
