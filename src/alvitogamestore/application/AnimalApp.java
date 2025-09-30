package alvitogamestore.application;

import alvitogamestore.annotation.Fancy;
import alvitogamestore.data.Animal;
import alvitogamestore.data.Cat;

@Fancy(name = "AnimalApp", tags = {"application", "java"})
public class AnimalApp {
    public static void main(String[] args) {
        Animal animal = new Cat();
        animal.name = "Sibul";
        animal.run();
    }
}
