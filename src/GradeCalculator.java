// Student Grade Calculator
// ------------------------------------------------------------
// This is a Java console application that calculates the total marks, average percentage, and grade of a student based on the marks entered by the user.
// ------------------------------------------------------------

import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Student Grade Calculator");
        System.out.println("-----------------------------------");

        int totalSubjects = 5;
        double[] marks = new double[totalSubjects];
        double total = 0;

        //Input marks for 5 subjects
        for (int i = 0; i < totalSubjects; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            marks[i] = sc.nextDouble();
            total += marks[i];
        }

        //Calculate average
        double average = total / totalSubjects;

        //Determine grade
        String grade;
        if (average >= 90) {
            grade = "A+";
        } else if (average >= 75) {
            grade = "A";
        } else if (average >= 60) {
            grade = "B";
        } else if (average >= 40) {
            grade = "C";
        } else {
            grade = "Fail";
        }

        //Display results
        System.out.println("\n---------- Result ----------");
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("-----------------------------");

        sc.close();
    }
}