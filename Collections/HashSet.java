import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
       HashSet<Integer> numbers = new HashSet<>();
       numbers.add(10);
       numbers.add(20);
       numbers.add(30);
       numbers.add(20);
       numbers.add(40);
       numbers.add(10);
       numbers.add(50);

       for (Integer number : numbers) {
        System.out.println(number);
       }

       System.out.println(numbers.contains(30));
       numbers.remove(Integer.valueOf(40));

       for (Integer number : numbers) {
        System.out.println(number);
       }

       System.out.println(numbers.size());

       List<Integer> nums = new ArrayList<>(numbers);

       for (Integer num : nums) {
        System.out.println(num);
       }

    }
    }
