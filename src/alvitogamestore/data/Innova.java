package alvitogamestore.data;

public class Innova implements Car {

    public void drive() {
        System.out.println("Drive Innova");
    }

    public int getTier() {
        return 6;
    }

    public String getBrand() {
        return "Toyota";
    }

    public boolean isMaintenance() {
        return false;
    }

    public boolean isBig() {
        return true;
    }
}
