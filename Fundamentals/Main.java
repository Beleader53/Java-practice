import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Your Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter number of subjects: ");
        int n = scanner.nextInt();

        if (n == 5) {
            double[] marks = new double[5];
            double sum = 0;
            
            System.out.println("Enter marks for 5 subjects:");
                for (int i = 0; i < marks.length; i++) {
                    marks[i] = scanner.nextInt();
                    if (marks[i] < 0 || marks[i] > 100) {
                        System.out.println("Invalid mark entered. Please enter marks between 0 and 100.");
                        i--;
                        continue;
                    }
                    sum += marks[i];
                }

            double average = sum / n;
            char grad;

            if (average >= 90) {
                grad = 'A';
            } else if (average >= 80) {
                grad = 'B';
            } else if (average >= 70) {
                grad = 'C';
            } else if (average >= 60) {
                grad = 'D';
            } else {
                grad = 'F';
            }

            
            System.out.println("Name: " + name);
            System.out.println("Marks: " + Arrays.toString(marks));
            System.out.println("Average: " + average);
            System.out.println("Grade: " + grad);

            if (average >= 50) {
                System.out.println("Pass");
            } else {
                System.out.println("Fail");
            }
        } else {
            System.out.println("Please enter marks for exactly 5 subjects.");
        }

        
        scanner.close();
        }
}
