class Person {
    String name;
    String address;
    final String country = "Indonesia";

    Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    Person(String name) {
        this(name, null);
    }

    Person() {
        this(null);
    }

    void greetings(String condition) {
        System.out.println("Good " + condition + " everyone, let me introduce myself, my name is " + name);
    }
}
