package alvitogamestore.application;

import static alvitogamestore.data.Application.PROCESSOR;
import static alvitogamestore.data.Constant.*;
import alvitogamestore.data.Country;
import alvitogamestore.util.MathUtil;

public class StaticApp {
    public static void main(String[] args) {
        System.out.println(APPLICATION);
        System.out.println(VERSION);

        System.out.println(MathUtil.sum(2,2,2,2,2));

        Country.City city = new Country.City();
        city.setName("Bekasi");
        System.out.println(city.getName());

        System.out.println(PROCESSOR);
    }
}
