package alvitogamestore.data;

public class GameApp {
    public static void main(String[] args) {
        Game game = new Game("Resident Evil 6", 99000);
        System.out.println(game.name);
        System.out.println(game.price);
        System.out.println(game);

        Game game2 = new Game("Resident Evil 6", 99000);

        System.out.println(game.equals(game2));
        System.out.println(game.hashCode() == game2.hashCode());
    }
}
