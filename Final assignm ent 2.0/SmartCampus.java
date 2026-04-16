import java.util.*;
import java.sql.*;

// DB Connection Class
class DBConnection {
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/smartcampus";
            String user = "root";
            String password = "Raj2914shrama.mysql"; // apna password daalo
              Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.out.println("❌ Database Connection Failed!");
            return null;
        }
    }
}

// Custom Exception
class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}

// Student Class
class Student {
    int id;
    String name;
    String email;

    public Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
}

// Course Class
class Course {
    int id;
    String name;
    double fee;

    public Course(int id, String name, double fee) {
        this.id = id;
        this.name = name;
        this.fee = fee;
    }
}

// Service Class (DB Operations + Thread)
class EnrollmentService {

    Connection con = DBConnection.getConnection();

    // Add Student
    public void addStudent(Student s) {
        try {
            String query = "INSERT INTO students VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, s.id);
            ps.setString(2, s.name);
            ps.setString(3, s.email);

            ps.executeUpdate();
            System.out.println("✅ Student Saved to DB");

        } catch (Exception e) {
            System.out.println("❌ Error adding student");
        }
    }

    // Add Course
    public void addCourse(Course c) {
        try {
            String query = "INSERT INTO courses VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, c.id);
            ps.setString(2, c.name);
            ps.setDouble(3, c.fee);

            ps.executeUpdate();
            System.out.println("✅ Course Saved to DB");

        } catch (Exception e) {
            System.out.println("❌ Error adding course");
        }
    }

    // Enroll Student (Thread)
    public void enrollStudent(int sid, int cid) {

        Thread t = new Thread(() -> {
            try {
                System.out.println("Processing enrollment...");
                Thread.sleep(2000);

                String query = "INSERT INTO enrollments VALUES (?, ?)";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, sid);
                ps.setInt(2, cid);

                ps.executeUpdate();

                System.out.println("✅ Enrollment Saved in DB");

            } catch (Exception e) {
                System.out.println("❌ Enrollment Error");
            }
        });

        t.start();
    }

    // View Students
    public void viewStudents() {
        try {
            String query = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " - " +
                        rs.getString("name") + " - " +
                        rs.getString("email"));
            }

        } catch (Exception e) {
            System.out.println("❌ Error fetching students");
        }
    }

    // View Enrollments
    public void viewEnrollments() {
        try {
            String query = "SELECT * FROM enrollments";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        "Student ID: " + rs.getInt("student_id") +
                        " → Course ID: " + rs.getInt("course_id"));
            }

        } catch (Exception e) {
            System.out.println("❌ Error fetching enrollments");
        }
    }
}

// Main Class
public class SmartCampus {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EnrollmentService service = new EnrollmentService();

        while (true) {
            System.out.println("\n--- Smart Campus System (MySQL) ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student");
            System.out.println("4. View Students");
            System.out.println("5. View Enrollments");
            System.out.println("6. Exit");

            try {
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        service.addStudent(new Student(id, name, email));
                        break;

                    case 2:
                        System.out.print("Course ID: ");
                        int cid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Course Name: ");
                        String cname = sc.nextLine();

                        System.out.print("Fee: ");
                        double fee = sc.nextDouble();

                        service.addCourse(new Course(cid, cname, fee));
                        break;

                    case 3:
                        System.out.print("Student ID: ");
                        int sid = sc.nextInt();

                        System.out.print("Course ID: ");
                        int cId = sc.nextInt();

                        service.enrollStudent(sid, cId);
                        break;

                    case 4:
                        service.viewStudents();
                        break;

                    case 5:
                        service.viewEnrollments();
                        break;

                    case 6:
                        System.exit(0);

                    default:
                        throw new InvalidInputException("Invalid Choice!");
                }

            } catch (Exception e) {
                System.out.println("❌ Invalid Input!");
                sc.nextLine();
            }
        }
    }
}