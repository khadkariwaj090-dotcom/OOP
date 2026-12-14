package WORKSHOP;

interface A {
    default void show() {
        System.out.println("Show from A");
    }
}

interface B {
    default void show() {
        System.out.println("Show from B");
    }
}

class C implements A, B {
    @Override
    public void show() {
        A.super.show();   // resolves the conflict using super
        B.super.show();
        System.out.println("Show from C");
    }
}

public class Question12 {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}