import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    ArrayList<Integer> grades = new ArrayList<>();

    Student(String name) {
        this.name = name;
    }

    void addGrade(int grade) {
        grades.add(grade);
    }

    double getAverage() {
        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.size();
    }

    int getHighest() {
        int max = Integer.MIN_VALUE;
        for (int g : grades) {
            if (g > max) max = g;
        }
        return max;
    }

    int getLowest() {
        int min = Integer.MAX_VALUE;
        for (int g : grades) {
            if (g < min) min = g;
        }
        return min;
    }
}

public class StudentGradeManager {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = readInt(sc);

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter student name: ");
            sc.nextLine(); // clear newline
            String name = sc.nextLine();

            Student s = new Student(name);

            System.out.print("Enter number of subjects: ");
            int subCount = readInt(sc);

            System.out.println("Enter marks:");
            for (int j = 0; j < subCount; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                int mark = readInt(sc); 
                s.addGrade(mark);
            }

            students.add(s);
        }

        System.out.println("\n----------- SUMMARY REPORT -----------");

        for (Student s : students) {
            System.out.println("\nStudent Name: " + s.name);
            System.out.println("Grades: " + s.grades);
            System.out.println("Average Score: " + String.format("%.2f", s.getAverage()));
            System.out.println("Highest Score: " + s.getHighest());
            System.out.println("Lowest Score: " + s.getLowest());
        }

        sc.close();
    }

    // SAFE INPUT METHOD
    public static int readInt(Scanner sc) {
        while (true) {
            if (sc.hasNextInt()) {
                return sc.nextInt();
            } else {
                System.out.print("Invalid input! Enter a number: ");
                sc.next(); // discard wrong input
            }
        }
    }
}

