/**
 * File: Student.java
 * * Represents a student in the registration system.
 */
import java.util.ArrayList;

public class Student {
    String name, rollNo, dob;
    double percentile;
    ArrayList<Course> myCourses = new ArrayList<>();

    Student(String name, String rollNo, double percentile, String dob) {
        this.name = name;
        this.rollNo = rollNo;
        this.percentile = percentile;
        this.dob = dob;
    }
}