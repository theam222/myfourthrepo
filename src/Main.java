class Course {
                                                            //task1
    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCredits() {
        return credits;
    }

    @Override
    public String toString() {
        return "Course{name='" + name +
                "', instructor='" + instructor +
                "', credits=" + credits + "}";
    }
}

public class Main {

    public static void main(String[] args) {

        Course course = new Course("OOP", "Dr. Lee", 6);

        System.out.println("Course information:");
        System.out.println(course);

        // Проверка геттеров
        System.out.println("Name: " + course.getName());
        System.out.println("Instructor: " + course.getInstructor());
        System.out.println("Credits: " + course.getCredits());
    }
}


                                                        //task2
                                                        class AssignmentTask {
    private String title;
    private Course course;
    private int estimatedHours;
    private int daysUntilDue;
    private boolean completed;
    public AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false; // по умолчанию не выполнено
    }
    public String getTitle() {
        return title;
    }
    public Course getCourse() {
        return course;
    }
    public int getEstimatedHours() {
        return estimatedHours;
    }
    public int getDaysUntilDue() {
        return daysUntilDue;
    }
    public boolean isCompleted() {
        return completed;
    }
    public void markCompleted() {
        completed = true;
    }
    public boolean isUrgent() {
        return daysUntilDue <= 2 && !completed;
    }
    @Override
    public String toString() {
        return "AssignmentTask{title='" + title +
                "', course='" + course.getName() +
                "', estHours=" + estimatedHours +
                ", dueIn=" + daysUntilDue +
                ", completed=" + completed + "}";
    }
}



                                                            //task3
class StudySession {
    private Course course;
    private int minutes;
    public StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }
    public Course getCourse() {
        return course;
    }
    public int getMinutes() {
        return minutes;
    }
    public double hours() {
        return minutes / 60.0;
    }
    @Override
    public String toString() {
        return "StudySession{course='" + course.getName() +
                "', minutes=" + minutes + "}";
    }
}

                                                //task4
import java.util.ArrayList;

public class CampusLifeApp {

    public static void main(String[] args) {

        // --- 1. Courses ---
        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course discrete = new Course("Discrete Math", "Dr. Kim", 5);
        Course english = new Course("English", "Ms. Brown", 3);

        ArrayList<Course> courses = new ArrayList<>();
        courses.add(oop);
        courses.add(discrete);
        courses.add(english);

        // --- 2. Assignment Tasks ---
        ArrayList<AssignmentTask> tasks = new ArrayList<>();

        tasks.add(new AssignmentTask("Lab 1", oop, 3, 1));
        tasks.add(new AssignmentTask("Project", oop, 10, 7));
        tasks.add(new AssignmentTask("Homework 2", discrete, 4, 2));
        tasks.add(new AssignmentTask("Essay", english, 5, 5));
        tasks.add(new AssignmentTask("Quiz Prep", discrete, 2, 0));

        // --- 3. Study Sessions ---
        ArrayList<StudySession> sessions = new ArrayList<>();

        sessions.add(new StudySession(oop, 90));
        sessions.add(new StudySession(discrete, 120));
        sessions.add(new StudySession(oop, 60));
        sessions.add(new StudySession(english, 45));

        // --- PRINT ALL COURSES ---
        System.out.println("=== Courses ===");
        for (Course c : courses) {
            System.out.println(c);
        }

        // --- PRINT ALL ASSIGNMENTS + URGENT ---
        System.out.println("\n=== Assignments ===");
        for (AssignmentTask t : tasks) {
            if (t.isUrgent()) {
                System.out.println(t + "  <-- URGENT");
            } else {
                System.out.println(t);
            }
        }

        // --- TOTAL ESTIMATED HOURS REMAINING ---
        int totalHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                totalHours += t.getEstimatedHours();
            }
        }

        System.out.println("\nTotal remaining estimated hours: " + totalHours);

        // --- TOTAL STUDY TIME PER COURSE ---
        System.out.println("\n=== Study Time Per Course (hours) ===");

        for (Course c : courses) {
            double totalStudyHours = 0;

            for (StudySession s : sessions) {
                if (s.getCourse() == c) {
                    totalStudyHours += s.hours();
                }
            }

            System.out.println(c.getName() + ": " + totalStudyHours + " hours");
        }

        // --- MARK ONE ASSIGNMENT AS COMPLETED ---
        AssignmentTask completedTask = tasks.get(0); // Lab 1
        completedTask.markCompleted();

        System.out.println("\nUpdated assignment:");
        System.out.println(completedTask);

        // --- RECALCULATE HOURS ---
        totalHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                totalHours += t.getEstimatedHours();
            }
        }

        System.out.println("New remaining estimated hours: " + totalHours);
    }
}