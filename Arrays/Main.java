import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter 10 integers: ");
        int n = scanner.nextInt();

        if (n != 10) {
            System.out.println("Please enter exactly 10 integers.");
        } else {
            System.out.print("Enter the integers: ");
            int[] integers = new int[10];
            for (int i = 0; i < n; i++){
                integers[i] = scanner.nextInt();
            }
            
            int max = findMax(integers);
            int min = findMin(integers);
            int sum = calculateSum(integers);

            double average = (double) sum / n;
            int oddCount = countOdd(integers);
            int evenCount = countEven(integers);
            System.out.println("Largest number: " + max);
            System.out.println("Smallest number: " + min);
            System.out.println("Sum: " + sum);
            System.out.println("Average: " + average);
            System.out.println("Even numbers count: " + evenCount);
            System.out.println("Odd numbers count: " + oddCount);

        }

        
        scanner.close();
        }
    
    public static int findMax (int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int findMin (int[] arr) {
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static int calculateSum (int[] arr) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    public static int countEven(int[] arr){
        int evenCount = 0;

        for (int i = 0; i < arr.length; i++){
            if (arr[i] % 2 == 0){
                evenCount++;
            }
        }

        return evenCount;
    }

    public static int countOdd(int[] arr){
        int oddCount = 0;

        for (int i = 0; i < arr.length; i++){
            if (arr[i] % 2 != 0){
                oddCount++;
            }
        }

        return oddCount;
    }
}
