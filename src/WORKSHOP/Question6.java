package WORKSHOP;

class Vehicles {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Cars extends Vehicles {
    @Override
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class Question6 {
    public static void main(String[] args) {
        Cars car = new Cars();
        car.start();
    }
}