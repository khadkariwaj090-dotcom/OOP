package WORKSHOP;

class Person {
    void displayInfo() {
        System.out.println("This is a person.");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("This is an employee.");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("This is a manager in the IT department.");
    }
}

public class Question2 {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.displayInfo();
        m.displayRole();
        m.displayDepartment();
    }
}
