class Person {
    String name;
    int age;

    // Super class constructor
    Person(String name, int age) {
        this.name = name;  // 'this' refers to current class variables
        this.age = age;
        System.out.println("Person constructor called");
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Student extends Person {
    int rollNo;

    // Sub class constructor
    Student(String name, int age, int rollNo) {
        super(name, age);   // (b) Calling super class constructor
        this.rollNo = rollNo;  // 'this' refers to subclass variable
        System.out.println("Student constructor called");
    }

    void show() {
        super.display();   // (a) Referring to super class method
        System.out.println("Roll No: " + this.rollNo);
    }
}
public class p1
 {
    public static void main(String[] args) {

        Student s1 = new Student("Shivani", 18, 101);
        s1.show();
    }
}