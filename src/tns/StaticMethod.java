package tns;

class Demo {

    static void show() {   // static method
        System.out.println("This is static method");
    }
}

public class StaticMethod {

    public static void main(String[] args) {

        Demo.show(); // called without object
    }
}