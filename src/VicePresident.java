class VicePresident extends Manager {
    VicePresident(String name) {
        super(name);
    }
    void sayHello(String name) {
        System.out.println("Hello " + name + ", My name is " + this.name + ". My position in this company is as Vice President");
    }
}
