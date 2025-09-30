public class ManagerApp {
    public static void main(String[] args) {
        var manager = new Manager("Muhammad Alvito");
        manager.sayHello("Rizky");

        var vicePresident = new VicePresident("Madisyahputra");
        vicePresident.sayHello("Doni");

        System.out.println(manager);
        System.out.println(manager.toString());
        System.out.println(vicePresident);
        System.out.println(vicePresident.toString());
    }
}
