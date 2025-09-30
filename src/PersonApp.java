public class PersonApp {
    public static void main(String[] args) {
        var person1 = new Person("Muhammad Alvito Madisyahputra", "Bekasi");

        System.out.println(person1.name);
        System.out.println(person1.address);
        System.out.println(person1.country);
        person1.greetings("morning");

        Person person2 = new Person("Doni");

        Person person3 = new Person();
        person3.name = "David";
        person3.address = "Tangerang";

        person3.greetings("night");

    }
}
