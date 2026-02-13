import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    int mark1, mark2, mark3;
    double average;
    char grade;

    // Constructor
    Student(int rollNo, String name, int mark1, int mark2, int mark3) {
        this.rollNo = rollNo;
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
        calculateResult();
    }

    // Method to calculate average and grade
    void calculateResult() {
        average = (mark1 + mark2 + mark3) / 3.0;

        if (average >= 90)
            grade = 'A';
        else if (average >= 75)
            grade = 'B';
        else if (average >= 50)
            grade = 'C';
        else
            grade = 'F';
    }

    // Display student details
    void display() {
        System.out.println("\n----- Student Report -----");
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Marks   : " + mark1 + ", " + mark2 + ", " + mark3);
        System.out.println("Average : " + average);
        System.out.println("Grade   : " + grade);
    }
}

public class StudentGradeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Roll No:");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Enter Marks for 3 Subjects:");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        Student s = new Student(roll, name, m1, m2, m3);
        s.display();

        sc.close();
    }
}
