// Parent class
class Teacher {

    String name;
    String subject;

    // Constructor
    Teacher(String name, String subject) {
        this.name = name;
        this.subject = subject;
    }

    void displayTeacher() {
        System.out.println("Name: " + name);
        System.out.println("Subject: " + subject);
    }
}

// Child class (reuse Teacher class)
class Student extends Teacher {

    int rollNo;
    String grade;

    // Constructor using super
    Student(String name, String subject, int rollNo, String grade) {
        super(name, subject);   // calling parent constructor
        this.rollNo = rollNo;
        this.grade = grade;
    }

    void displayStudent() {
        displayTeacher();   // reuse parent method
        System.out.println("Roll No: " + rollNo);
        System.out.println("Grade: " + grade);
    }
}

// Main class
public class p4 {
    public static void main(String[] args) {

        Student s = new Student("Anjali", "Mathematics", 101, "A");

        System.out.println("Student Details:");
        s.displayStudent();
    }
}