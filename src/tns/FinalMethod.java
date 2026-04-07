package tns;

class Parent {

    final void show() {
        System.out.println("This is final method");
    }
}

class Child extends Parent {

    // void show() { } //Error: cannot override final method

    void display() {
        System.out.println("Child class method");
    }
}

public class FinalMethod {

    public static void main(String[] args) {

        Child c = new Child();
        c.show();
        c.display();
    }
}