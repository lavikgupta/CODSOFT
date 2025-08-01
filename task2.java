import java.util.*;

public class task2 {
    public static void main(String[] args) {
        System.out.println("Student Grade Calculator");
        Scanner sc = new Scanner(System.in);
        System.out.print("Name :");
        String name = sc.nextLine();
        System.out.print("Roll No :");
        int rollno = sc.nextInt();
        System.out.println("Enter the marks of each subject:");
        String[] subject = { "Maths", "English", "Physics", "Chemistry", "Social" };
        int marks[] = new int[5];
        int total = 0;
        for (int i = 0; i < subject.length; i++) {
            System.out.print(subject[i] + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }
        double avg = (total / 5);
        char grade;
        if (avg >= 90) {
            grade = 'A';
        } else if (avg >= 80 && avg < 90) {
            grade = 'B';
        } else if (avg >= 70 && avg < 80) {
            grade = 'C';
        } else if (avg >= 60 && avg < 70) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        System.out.println("Total Marks =" + total + "  " + "Average Percentage =" + avg + " " + "Grade = " + grade);

    }
}
