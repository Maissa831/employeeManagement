package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CompanyArrayList implements IGestion<Employee> {

    private ArrayList<Employee> employees = new ArrayList<>();

    @Override
    public void addEmployee(Employee e) {
        employees.add(e);
    }

    @Override
    public boolean searchEmployee(String name) {
        for (Employee e : employees) {
            if (e.getLastName().equals(name))
                return true;
        }
        return false;
    }

    @Override
    public boolean searchEmployee(Employee e) {
        return employees.contains(e);
    }

    @Override
    public void deleteEmployee(Employee e) {
        employees.remove(e);
    }

    @Override
    public void displayEmployee() {
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    @Override
    public void sortEmployeeById() {
        Collections.sort(employees);
    }

    @Override
    public void sortEmployeeByDepartementNameAndGrade() {
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                int result = e1.getDepartmentName().compareTo(e2.getDepartmentName());
                if (result == 0) {
                    return Integer.compare(e1.getGrade(), e2.getGrade());
                }
                return result;
            }
        });
    }

}