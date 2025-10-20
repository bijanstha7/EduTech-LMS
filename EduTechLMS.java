import java.util.*;

public class EduTechLMS {

    // User class for registration and login
    static class User {
        String username;
        String password;
        String role; // student or instructor

        public User(String username, String password, String role) {
            this.username = username;
            this.password = password;
            this.role = role;
        }

        public void logout() {
            System.out.println(username + " logged out.");
        }
    }

    // Student class inherits User
    static class Student extends User {
        List<Course> enrolledCourses = new ArrayList<>();
        Map<Course, String> assignmentsStatus = new HashMap<>(); // Mapping course to assignment status

        public Student(String username, String password) {
            super(username, password, "student");
        }

        public void enrollInCourse(Course course) {
            enrolledCourses.add(course);
            assignmentsStatus.put(course, "Not Started");
        }

        public void completeAssignment(Course course, String status) {
            assignmentsStatus.put(course, status);
        }

        public void viewProgress() {
            System.out.println("Progress for " + username + ":");
            for (Map.Entry<Course, String> entry : assignmentsStatus.entrySet()) {
                System.out.println(entry.getKey().getCourseName() + " - " + entry.getValue());
            }
        }
    }

    // Instructor class inherits User
    static class Instructor extends User {
        List<Course> createdCourses = new ArrayList<>();

        public Instructor(String username, String password) {
            super(username, password, "instructor");
        }

        public void createCourse(String courseId, String courseName) {
            createdCourses.add(new Course(courseId, courseName));
        }

        public void gradeAssignment(Student student, Course course, String grade) {
            System.out.println("Grading " + student.username + "'s assignment for " + course.getCourseName() + ": " + grade);
        }

        public void viewAllCourses() {
            System.out.println("Courses created by " + username + ":");
            for (Course course : createdCourses) {
                System.out.println(course.getCourseName());
            }
        }
    }

    // Course class for course management
    static class Course {
        String courseId;
        String courseName;

        public Course(String courseId, String courseName) {
            this.courseId = courseId;
            this.courseName = courseName;
        }

        public String getCourseName() {
            return courseName;
        }
    }

    // Main method for running the program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<User> users = new ArrayList<>();
        List<Course> courses = new ArrayList<>();
        Student loggedInStudent = null;
        Instructor loggedInInstructor = null;

        while (true) {
            System.out.println("\nWelcome to EduTech LMS");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Create Course (For Instructors)");
            System.out.println("4. View Courses");
            System.out.println("5. Enroll in Course (For Students)");
            System.out.println("6. Complete Assignment (For Students)");
            System.out.println("7. View Progress (For Students)");
            System.out.println("8. Grade Assignment (For Instructors)");
            System.out.println("9. Logout");
            System.out.println("10. Exit");
            System.out.print("Select an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    // Register User
                    System.out.print("Enter Username: ");
                    String regUsername = scanner.nextLine();
                    System.out.print("Enter Password: ");
                    String regPassword = scanner.nextLine();
                    System.out.print("Enter Role (student/instructor): ");
                    String regRole = scanner.nextLine();
                    if (regRole.equals("student")) {
                        users.add(new Student(regUsername, regPassword));
                    } else if (regRole.equals("instructor")) {
                        users.add(new Instructor(regUsername, regPassword));
                    }
                    System.out.println("User registered successfully.");
                    break;

                case 2:
                    // Login User
                    System.out.print("Enter Username: ");
                    String loginUsername = scanner.nextLine();
                    System.out.print("Enter Password: ");
                    String loginPassword = scanner.nextLine();
                    boolean loginSuccess = false;

                    for (User user : users) {
                        if (user.username.equals(loginUsername) && user.password.equals(loginPassword)) {
                            if (user instanceof Student) {
                                loggedInStudent = (Student) user;
                                System.out.println("Welcome Student: " + loginUsername);
                            } else if (user instanceof Instructor) {
                                loggedInInstructor = (Instructor) user;
                                System.out.println("Welcome Instructor: " + loginUsername);
                            }
                            loginSuccess = true;
                            break;
                        }
                    }
                    if (!loginSuccess) {
                        System.out.println("Invalid username or password.");
                    }
                    break;

                case 3:
                    // Create Course (Only for Instructors)
                    if (loggedInInstructor != null) {
                        System.out.print("Enter Course ID: ");
                        String courseId = scanner.nextLine();
                        System.out.print("Enter Course Name: ");
                        String courseName = scanner.nextLine();
                        loggedInInstructor.createCourse(courseId, courseName);
                        courses.add(new Course(courseId, courseName));
                        System.out.println("Course created successfully.");
                    } else {
                        System.out.println("You must be logged in as an instructor.");
                    }
                    break;

                case 4:
                    // View Courses
                    if (courses.isEmpty()) {
                        System.out.println("No courses available.");
                    } else {
                        System.out.println("\nList of Courses:");
                        for (Course course : courses) {
                            System.out.println(course.getCourseName());
                        }
                    }
                    break;

                case 5:
                    // Enroll in Course (For Students)
                    if (loggedInStudent != null) {
                        System.out.print("Enter Course Name to Enroll: ");
                        String courseToEnroll = scanner.nextLine();
                        boolean enrolled = false;
                        for (Course course : courses) {
                            if (course.getCourseName().equals(courseToEnroll)) {
                                loggedInStudent.enrollInCourse(course);
                                System.out.println("Successfully enrolled in " + courseToEnroll);
                                enrolled = true;
                                break;
                            }
                        }
                        if (!enrolled) {
                            System.out.println("Course not found.");
                        }
                    } else {
                        System.out.println("You must be logged in as a student.");
                    }
                    break;

                case 6:
                    // Complete Assignment (For Students)
                    if (loggedInStudent != null) {
                        System.out.print("Enter Course Name to Complete Assignment: ");
                        String courseName = scanner.nextLine();
                        System.out.print("Enter Assignment Status (Completed/Not Started/In Progress): ");
                        String status = scanner.nextLine();
                        for (Course course : loggedInStudent.enrolledCourses) {
                            if (course.getCourseName().equals(courseName)) {
                                loggedInStudent.completeAssignment(course, status);
                                System.out.println("Assignment status updated.");
                                break;
                            }
                        }
                    } else {
                        System.out.println("You must be logged in as a student.");
                    }
                    break;

                case 7:
                    // View Progress (For Students)
                    if (loggedInStudent != null) {
                        loggedInStudent.viewProgress();
                    } else {
                        System.out.println("You must be logged in as a student.");
                    }
                    break;

                case 8:
                    // Grade Assignment (For Instructors)
                    if (loggedInInstructor != null) {
                        System.out.print("Enter Student Username: ");
                        String studentUsername = scanner.nextLine();
                        System.out.print("Enter Course Name: ");
                        String courseName = scanner.nextLine();
                        System.out.print("Enter Grade: ");
                        String grade = scanner.nextLine();
                        for (User user : users) {
                            if (user instanceof Student && user.username.equals(studentUsername)) {
                                loggedInInstructor.gradeAssignment((Student) user, new Course(courseName, courseName), grade);
                                break;
                            }
                        }
                    } else {
                        System.out.println("You must be logged in as an instructor.");
                    }
                    break;

                case 9:
                    // Logout
                    if (loggedInStudent != null) {
                        loggedInStudent.logout();
                        loggedInStudent = null;
                    }
                    if (loggedInInstructor != null) {
                        loggedInInstructor.logout();
                        loggedInInstructor = null;
                    }
                    break;

                case 10:
                    // Exit
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
