import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
       ArrayList<Integer> numbers = new ArrayList<>();

       numbers.add(10);
       numbers.add(25);
       numbers.add(5);
       numbers.add(40);
       numbers.add(15);
       numbers.add(30);
       numbers.add(25);

       for (int number : numbers){
        System.out.println(number);
       }

       int max = numbers.get(0);
       int min = numbers.get(0);

       for (int i = 0; i < numbers.size(); i++){
        

        if (max < numbers.get(i)) {
            max = numbers.get(i);
        }

       } 

       System.out.println("Largest Number: " + max);

       for (int i = 0; i < numbers.size(); i++){

        if (numbers.get(i) < min) {
            min = numbers.get(i);
        }

       } 

       System.out.println("Smallest Number: " + min);

       int sum = 0;
       for (int i = 0; i < numbers.size(); i++){
        sum += numbers.get(i);
       }

       System.out.println("Sum: " + sum);

       double average = (double) sum / numbers.size();
       System.out.println("Average: " + average);

       int count = 0;
       for (int i = 0; i < numbers.size(); i++){
        if (numbers.get(i) == 25) {
            count++;
        }
    }
        System.out.println("Occurence of 25: " + count);

        numbers.remove(Integer.valueOf(25));
        numbers.remove(Integer.valueOf(25));

        for (int number : numbers){
            System.out.println(number);
       }



    }
    }
