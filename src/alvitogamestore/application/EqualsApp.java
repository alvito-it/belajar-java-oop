package alvitogamestore.application;

public class EqualsApp {
    public static void main(String[] args) {
        String first = "Muhammad Alvito";
        first = first + " " + "Madisyahputra";

        System.out.println(first);

        String second = "Muhammad Alvito Madisyahputra";

        System.out.println(second);

        System.out.println(first == second);
        System.out.println(first.equals(second));

        String third = "Muhammad Alvito Madisyahputra";

        System.out.println(second == third);
        System.out.println(second.equals(third));

        System.out.println(first == third);
        System.out.println(first.equals(third));

//        System.out.println(first.equals(second));
    }
}
