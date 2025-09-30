package alvitogamestore.application;

import alvitogamestore.data.City;
import alvitogamestore.data.Location;

public class LocationApp {
    public static void main(String[] args) {
        // Location location = new Location(); // ERROR
        City city = new City();
        city.name = "Bekasi";

        System.out.println(city.name);
    }
}
