public class PolymorphismApp {
    public static void main(String[] args) {
        Employee employee = new Employee("Alvito");
        employee.sayHello("Rizky");

        employee = new Manager("Alvito");
        employee.sayHello("Rizky");

        employee = new VicePresident("Alvito");
        employee.sayHello("Rizky");

        sayHello(new Employee("Rizky"));
        sayHello(new Manager("Rizky"));
        sayHello(new VicePresident("Rizky"));
    }

    static void sayHello(Employee employee){
        if(employee instanceof VicePresident) {
            VicePresident vicePresident = (VicePresident) employee;
            System.out.println("Hello VP " + vicePresident.name);
        } else if (employee instanceof Manager) {
            Manager manager = (Manager) employee;
            System.out.println("Hello Manager " + manager.name);
        } else {
            System.out.println("Hello " + employee.name);
        }
    }
}
