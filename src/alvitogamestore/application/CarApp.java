package alvitogamestore.application;

import alvitogamestore.data.Avanza;
import alvitogamestore.data.Car;

public class CarApp {
    public static void main(String[] args) {
        Car car = new Avanza();
        System.out.println(car.getTier());
        car.drive();
    }
}
