import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() { 
        return name;
     }
    public double getGrade() {
         return grade; 
        }
}

public class Student_Grade_Tracker {
    public static void main(String[] eloquence) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        
        System.out.println("=== Student Grade Tracker ===");
        
        while (true) {
            System.out.print("Enter student name (or type 'exit' to finish): ");
            String name = sc.nextLine().trim();
            if (name.equalsIgnoreCase("exit")) {
                break;
            }
            
            System.out.print("Enter grade for " + name + ": ");
            try {
                double grade = Double.parseDouble(sc.nextLine());
                if (grade < 0 || grade > 100) {
                    System.out.println("Invalid entry. Grade must be between 0 and 100.");
                    continue;
                }
                students.add(new Student(name, grade));
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number for the grade.");
            }
        }

        if (students.isEmpty()) {
            System.out.println("No student records data found.");
            sc.close();
            return;
        }

        // Calculations
        double total = 0;
        double highest = students.get(0).getGrade();
        double lowest = students.get(0).getGrade();

        for (Student s : students) {
            double currentGrade = s.getGrade();
            total += currentGrade;
            if (currentGrade > highest) highest = currentGrade;
            if (currentGrade < lowest) lowest = currentGrade;
        }

        double average = total / students.size();

        // Performance Summary Report
        System.out.println("\n--- Summary Report ---");
        System.out.printf("%-20s %-10s\n", "Student Name", "Grade");
        System.out.println("--------------------------------");
        for (Student s : students) {
            System.out.printf("%-20s %-10.2f\n", s.getName(), s.getGrade());
        }
        System.out.println("--------------------------------");
        System.out.printf("Total Students: %d\n", students.size());
        System.out.printf("Average Score:  %.2f\n", average);
        System.out.printf("Highest Score:  %.2f\n", highest);
        System.out.printf("Lowest Score:   %.2f\n", lowest);
        
        sc.close();
    }
}

