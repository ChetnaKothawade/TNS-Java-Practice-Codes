package tns;

class Student2 {

    int rollNo;
    String name;
    static String college = "ABC College"; // static variable

    Student2(int r, String n) {
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println(rollNo + " " + name + " " + college);
    }
}

public class StaticVariable {

    public static void main(String[] args) {

        Student2 s1 = new Student2(1, "Chetna");
        Student2 s2 = new Student2(2, "Rahul");

        s1.display();
        s2.display();
    }
}