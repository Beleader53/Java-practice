public class Student {
    private String name;
    private int age;
    private int studentId;
    private double gpa;

    public Student(String name, int age, int studentId, double gpa){
        setName(name);
        setAge(age);
        setStudentId(studentId);
        setGpa(gpa);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getStudentId() {
        return studentId;
    }

    public double getGpa() {
        return gpa;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age must be a positive number.");
        }
    }
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    public void setGpa(double gpa) {
        if (gpa >= 0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("GPA must be a number between 0 and 4.0.");
        }
    }

    public static void displayStudentInfo(Student student) {
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("GPA: " + student.getGpa());
    }

    
}
