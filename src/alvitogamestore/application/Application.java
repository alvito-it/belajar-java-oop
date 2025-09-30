package alvitogamestore.application;

import alvitogamestore.data.*;

public class Application {
    public static void main(String[] args) {
        Game game = new Game("Resident Evil 6", 99000);
        System.out.println(game.name);
        System.out.println(game.price);

        User user = new User();
    }
}
