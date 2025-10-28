/**
 * File: Course.java
 * * Represents a single course in the registration system.
 */
public class Course {
    String code, name, professor;
    int maxSeats = 50;
    int enrolled = 0;

    Course(String code, String name, String professor) {
        this.code = code;
        this.name = name;
        this.professor = professor;
    }

    boolean hasSeat() { return enrolled < maxSeats; }
    void enroll() { enrolled++; }
    void drop() { enrolled--; }

    public String toString() {
        return code + " - " + name + " | Seats: " + enrolled + "/" + maxSeats;
    }

    public String detailedString() {
        return code + " - " + name + " | Professor: " + professor + " | Seats: " + enrolled + "/" + maxSeats;
    }
}