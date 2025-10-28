/**
 * File: CourseRegistrationSystem.java
 * * Main class for the Course Registration System.
 * Contains all GUI logic and the main method to run the application.
 */
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class CourseRegistrationSystem {
    private ArrayList<Course> courses = new ArrayList<>();
    private ArrayList<Student> students = new ArrayList<>(); // All registered students

    public CourseRegistrationSystem() {
        // Predefined courses with professors
        courses.add(new Course("M11", "Computer Science", "Dr. Sharma"));
        courses.add(new Course("M12", "Mechanical Engineering", "Dr. Mehta"));
        courses.add(new Course("M13", "Electrical Engineering", "Dr. Kapoor"));
        courses.add(new Course("M14", "Chemical Engineering", "Dr. Iyer"));
        courses.add(new Course("M15", "Electronics & Telecommunication", "Dr. Rao"));

        showLoginWindow();
    }

    // Login window
    private void showLoginWindow() {
        JFrame loginFrame = new JFrame("Course Registration Login");
        loginFrame.setSize(400, 200);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setLayout(new GridLayout(3, 1, 10, 10));

        JLabel label = new JLabel("Select User Type", SwingConstants.CENTER);
        JButton studentBtn = new JButton("Student");
        JButton adminBtn = new JButton("Administrator");

        loginFrame.add(label);
        loginFrame.add(studentBtn);
        loginFrame.add(adminBtn);

        // Student button
        studentBtn.addActionListener(e -> {
            loginFrame.dispose();
            showStudentCredentialsForm();
        });

        // Admin button with password check
        adminBtn.addActionListener(e -> {
            String pass = JOptionPane.showInputDialog(null, "Enter Admin Password:");
            if ("admin123".equals(pass)) {
                loginFrame.dispose();
                showAdminWindow();
            } else {
                JOptionPane.showMessageDialog(null, "Wrong Admin Password!");
            }
        });

        loginFrame.setVisible(true);
    }

    // Student credentials form
    private void showStudentCredentialsForm() {
        JFrame frame = new JFrame("Student Credentials");
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(5, 2, 10, 10));

        JTextField nameField = new JTextField();
        JTextField rollField = new JTextField();
        JTextField percentileField = new JTextField();
        JTextField dobField = new JTextField();

        frame.add(new JLabel("Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Entrance Exam Roll No:"));
        frame.add(rollField);
        frame.add(new JLabel("Percentile:"));
        frame.add(percentileField);
        frame.add(new JLabel("Date of Birth (DD/MM/YYYY):"));
        frame.add(dobField);

        JButton submitBtn = new JButton("Submit");
        frame.add(new JLabel()); // empty cell
        frame.add(submitBtn);

        submitBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                String roll = rollField.getText();
                double percentile = Double.parseDouble(percentileField.getText());
                String dob = dobField.getText();

                if(name.isEmpty() || roll.isEmpty() || dob.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill all fields!");
                    return;
                }

                Student student = new Student(name, roll, percentile, dob);
                frame.dispose();
                showStudentWindow(student);
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Percentile!");
            }
        });

        frame.setVisible(true);
    }

    // Student GUI
    private void showStudentWindow(Student student) {
        JFrame frame = new JFrame("Student Panel - " + student.name);
        frame.setSize(750, 450);
        frame.setLayout(new BorderLayout());

        JTextArea display = new JTextArea();
        display.setEditable(false);
        display.setFont(new Font("Consolas", Font.PLAIN, 14));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 6, 10, 10));
        JButton viewCoursesBtn = new JButton("1) View All Courses");
        JButton enrollBtn = new JButton("2) Enroll Course");
        JButton myCoursesBtn = new JButton("3) Check Final Enrolled Courses");
        JButton dropBtn = new JButton("4) Drop Course");
        JButton submitBtn = new JButton("Submit");
        JButton switchToAdminBtn = new JButton("Switch to Admin");

        buttonPanel.add(viewCoursesBtn);
        buttonPanel.add(enrollBtn);
        buttonPanel.add(myCoursesBtn);
        buttonPanel.add(dropBtn);
        buttonPanel.add(submitBtn);
        buttonPanel.add(switchToAdminBtn);

        frame.add(new JScrollPane(display), BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        viewCoursesBtn.addActionListener(e -> {
            display.setText("Available Courses:\n\n");
            for (Course c : courses) display.append(c + "\n");
        });

        enrollBtn.addActionListener(e -> {
            String code = JOptionPane.showInputDialog(frame, "Enter Course Code to Enroll:");
            if (code == null) return;
            for (Course c : courses) {
                if (c.code.equalsIgnoreCase(code)) {
                    if (c.hasSeat()) {
                        if (student.myCourses.contains(c)) {
                            JOptionPane.showMessageDialog(frame, "Already Enrolled!");
                            return;
                        }
                        c.enroll();
                        student.myCourses.add(c);
                        JOptionPane.showMessageDialog(frame, "Enrolled in " + c.name);
                    } else {
                        JOptionPane.showMessageDialog(frame, "No Seats Available!");
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Course Not Found!");
        });

        myCoursesBtn.addActionListener(e -> {
            display.setText("My Registered Courses:\n\n");
            if (student.myCourses.isEmpty())
                display.append("No courses registered.\n");
            else
                for (Course c : student.myCourses)
                    display.append(c.detailedString() + "\n"); // shows professor
        });

        dropBtn.addActionListener(e -> {
            String code = JOptionPane.showInputDialog(frame, "Enter Course Code to Drop:");
            if (code == null) return;
            for (Course c : student.myCourses) {
                if (c.code.equalsIgnoreCase(code)) {
                    c.drop();
                    student.myCourses.remove(c);
                    JOptionPane.showMessageDialog(frame, "Dropped " + c.name);
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "You are not enrolled in this course!");
        });

        submitBtn.addActionListener(e -> {
            students.add(student); // save student for admin view
            frame.dispose();
            JOptionPane.showMessageDialog(null, "Thank you for registering, " + student.name + "!");
            showLoginWindow(); // back to login for next student/admin
        });

        // Switch to Admin
        switchToAdminBtn.addActionListener(e -> {
            frame.dispose();
            String pass = JOptionPane.showInputDialog(null, "Enter Admin Password:");
            if ("admin123".equals(pass)) {
                showAdminWindow();
            } else {
                JOptionPane.showMessageDialog(null, "Wrong Admin Password!");
                showStudentWindow(student); // return to student if password wrong
            }
        });

        frame.setVisible(true);
    }

    // Admin GUI
    private void showAdminWindow() {
        JFrame frame = new JFrame("Administrator Panel");
        frame.setSize(850, 500);
        frame.setLayout(new BorderLayout());

        JTextArea display = new JTextArea();
        display.setEditable(false);
        display.setFont(new Font("Consolas", Font.PLAIN, 14));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        JButton viewCoursesBtn = new JButton("View All Courses");
        JButton addBtn = new JButton("Add Course");
        JButton removeBtn = new JButton("Remove Course");
        JButton viewStudentsBtn = new JButton("View Registered Students");
        JButton switchToStudentBtn = new JButton("Switch to Student");

        buttonPanel.add(viewCoursesBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(removeBtn);
        buttonPanel.add(viewStudentsBtn);
        buttonPanel.add(switchToStudentBtn);

        frame.add(new JScrollPane(display), BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        viewCoursesBtn.addActionListener(e -> {
            display.setText("All Courses:\n\n");
            for (Course c : courses) display.append(c.detailedString() + "\n");
        });

        // Add course with cancel-safe
        addBtn.addActionListener(e -> {
            String code = JOptionPane.showInputDialog(frame, "Enter Course Code:");
            if (code == null) return; // Cancel pressed

            String name = JOptionPane.showInputDialog(frame, "Enter Course Name:");
            if (name == null) return; // Cancel pressed

            String professor = JOptionPane.showInputDialog(frame, "Enter Professor Name:");
            if (professor == null) return; // Cancel pressed

            courses.add(new Course(code, name, professor));
            JOptionPane.showMessageDialog(frame, "Course Added Successfully!");
        });

        removeBtn.addActionListener(e -> {
            String code = JOptionPane.showInputDialog(frame, "Enter Course Code to Remove:");
            if (code == null) return;
            for (Course c : courses) {
                if (c.code.equalsIgnoreCase(code)) {
                    courses.remove(c);
                    JOptionPane.showMessageDialog(frame, "Course Removed Successfully!");
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Course Not Found!");
        });

        viewStudentsBtn.addActionListener(e -> {
            display.setText("Registered Students:\n\n");
            if(students.isEmpty()) {
                display.append("No students have registered yet.\n");
                return;
            }
            for(Student s : students) {
                display.append("Name: " + s.name + "\n");
                display.append("Roll No: " + s.rollNo + "\n");
                display.append("Percentile: " + s.percentile + "\n");
                display.append("DOB: " + s.dob + "\n");
                display.append("Enrolled Courses:\n");
                if(s.myCourses.isEmpty()) display.append("  None\n");
                else {
                    for(Course c : s.myCourses)
                        display.append("  " + c.detailedString() + "\n");
                }
                display.append("\n----------------------\n\n");
            }
        });

        // Switch to Student
        switchToStudentBtn.addActionListener(e -> {
            frame.dispose();
            showStudentCredentialsForm();
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CourseRegistrationSystem::new);
    }
}