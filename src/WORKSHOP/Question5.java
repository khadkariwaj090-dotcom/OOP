package WORKSHOP;

class Animal5 {
    Animal5() {
        System.out.println("Animal created");
    }
}

class Dogs extends Animal5 {
    Dogs() {
        super();
        System.out.println("Dog created");
    }
}

public class Question5 {
    public static void main(String[] args) {
        Dogs d = new Dogs();
    }
}