import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
       HashMap<String, Integer> student = new HashMap<>();
       student.put("Abebe", 85);
       student.put("Meron", 92);
       student.put("Dawit", 76);
       student.put("Sara", 89);
       student.put("John", 65);

       System.out.println("Student Grades:" + student.entrySet());

       System.out.println("Meron's Grade: " + student.get("Meron"));

       student.put("John", 78);
        System.out.println("Student Grades:" + student.entrySet());


       System.out.println(student.containsKey("Sara"));

       student.remove("Dawit");

       System.out.println(student.size());

    }
    }
