import java.util.Scanner;

public class Student {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter Index number: ");
        String indexNumber = scanner.nextLine();

        System.out.println("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter gender: ");
        String gender = scanner.nextLine();

        System.out.println("Enter department: ");
        String department = scanner.nextLine();

        System.out.println("Enter level: ");
        int level = scanner.nextInt();

        System.out.println("Enter GPA: ");
        double gpa = scanner.nextDouble();

        String adultStatus = (age>= 18) ? "YES" : "NO";
        String academicStatus ;

        if (gpa >= 3.5 && gpa <= 4.0){
            academicStatus = "First class";
        } else if (gpa >= 3.0 && gpa < 3.5 ){
            academicStatus = "Second class Upper";
        } else if (gpa >= 2.5 && gpa < 3.0){
            academicStatus = "Second class Lower";
        } else {
            academicStatus = "Pass";
        }

        System.out.println("\n==== STUDENT PROFILE ====");
        System.out.println("Name: " + fullName);
        System.out.println("Index: " + indexNumber);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.println("GPA: " + gpa);
        System.out.println();
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic class: " + academicStatus);
        System.out.println("=============================");

    }
}
