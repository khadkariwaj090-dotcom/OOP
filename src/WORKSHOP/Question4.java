package WORKSHOP;

interface Flyable {
    void fly();
}

class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird is flying");
    }
}

class Animal4 {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Eagle extends Animal4 implements Flyable {
    public void fly() {
        System.out.println("Eagle is flying high");
    }
}

public class Question4 {
    public static void main(String[] args) {
        Eagle e = new Eagle();
        e.eat();
        e.fly();
    }
}