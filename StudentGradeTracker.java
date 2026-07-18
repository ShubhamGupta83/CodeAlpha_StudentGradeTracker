package codeAlpha;

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("How many students' data is to be entered?");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Name of Students: ");
            String name = sc.next();
            System.out.print("Enter grade: ");
            double grade = sc.nextDouble();
            students.add(new Student(name, grade));
        }

        // Calculations of grades
        double sum = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;

        for (Student s : students) {
            sum += s.grade;
            if (s.grade > highest) highest = s.grade;
            if (s.grade < lowest) lowest = s.grade;
        }

        // Summary Report
        System.out.println("\n--- Summary Report ---");
        System.out.println("Average Grade: " + (sum / students.size()));
        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);
        
        sc.close();
    }
}
