package org.example;

public class Main {
    public static void main(String[] args) {
        CompanyArrayList company = new CompanyArrayList();

        Employee e1 = new Employee(3, "Ben Ali", "Sami", "IT", 2);
        Employee e2 = new Employee(1, "Trabelsi", "Amel", "HR", 3);
        Employee e3 = new Employee(2, "Gharbi", "Walid", "IT", 1);

        company.addEmployee(e1);
        company.addEmployee(e2);
        company.addEmployee(e3);

        System.out.println("--- Display ---");
        company.displayEmployee();

        System.out.println("Search by name: " + company.searchEmployee("Gharbi"));
        System.out.println("Search by object: " + company.searchEmployee(e2));

        System.out.println("--- Sorted by id ---");
        company.sortEmployeeById();
        company.displayEmployee();

        System.out.println("--- Sorted by department and grade ---");
        company.sortEmployeeByDepartementNameAndGrade();
        company.displayEmployee();

        company.deleteEmployee(e1);
        System.out.println("--- After deleting e1 ---");
        company.displayEmployee();
    }
}