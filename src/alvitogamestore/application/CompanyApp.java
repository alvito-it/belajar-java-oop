package alvitogamestore.application;

import alvitogamestore.data.Company;

public class CompanyApp {
    public static void main(String[] args) {
        Company company = new Company();
        company.setName("Alvito Game Store");
        System.out.println(company.getName());

        Company.Employee employee = company.new Employee();
        employee.setName("Alvito");
        System.out.println(employee.getName());
        System.out.println(employee.getCompany());
    }
}
