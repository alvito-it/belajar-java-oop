package alvitogamestore.application;

import alvitogamestore.data.Customer;
import alvitogamestore.data.Level;

public class EnumApp {
    public static void main(String[] args) {
        Customer customer = new Customer();
        customer.setName("Alvito");
        customer.setLevel(Level.PREMIUM);
        System.out.println(customer.getName());
        System.out.println(customer.getLevel());
        System.out.println(customer.getLevel().getDescription());

        String levelName = Level.VIP.name();
        System.out.println(levelName instanceof String);

        Level level = Level.valueOf(levelName);
        System.out.println(level instanceof Level);

        Level[] levels = Level.values();
        System.out.println(levels);

        for(var lev : levels) {
            System.out.println(lev);
        }
    }
}
