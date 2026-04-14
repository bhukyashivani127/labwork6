class Course {

    int id;
    String description;
    int duration;     // in months
    double fees;

    // Parameterized Constructor
    Course(int id, String description, int duration, double fees) {
        this.id = id;
        this.description = description;
        this.duration = duration;
        this.fees = fees;
    }

    // Method to display data
    void GetData() {
        System.out.println("Course ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Fees: " + fees);
        System.out.println("-------------------------");
    }
}

public class p6 {
    public static void main(String[] args) {
        Course[] courses = new Course[5];
        courses[0] = new Course(101, "Java Programming", 6, 15000);
        courses[1] = new Course(102, "Python Programming", 4, 12000);
        courses[2] = new Course(103, "Web Development", 5, 18000);
        courses[3] = new Course(104, "Data Science", 8, 25000);
        courses[4] = new Course(105, "Machine Learning", 6, 30000);
        for (int i = 0; i < courses.length; i++) {
            courses[i].GetData();
        }
    }
}
