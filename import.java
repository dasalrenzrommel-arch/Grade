import java.util.Scanner;

public class GradeChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter grade: ");
        int grade = input.nextInt();

        if (grade >= 90) {
            System.out.println("Excellent");
        } else if (grade >= 75) {
            System.out.println("Passed");
        } else {
            System.out.println("Failed");
        }

        input.close();
    }
}