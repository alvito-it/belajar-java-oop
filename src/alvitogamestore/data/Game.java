package alvitogamestore.data;

import java.util.Objects;

public class Game {
    public String name;
    public int price;

    public Game(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return "Game name: " + name + ", price: " + price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Game game = (Game) o;

        if (price != game.price) return false;
        return Objects.equals(name, game.name);
    }

    @Override
    public int hashCode() {
        int result = name != null ? name.hashCode() : 0;
        result = 31 * result + price;
        return result;
    }

    //    public boolean equals(Object o) {
//        if(this == o) return true;
//        if(!(o instanceof Game)) {
//            return false;
//        }
//
//        Game game = (Game) o;
//
//        if(this.price != game.price) {
//            return false;
//        }
//
//        if(this.name != null) {
//            return this.name.equals(game.name);
//        } else {
//            return game.name == null;
//        }
//    }
}
