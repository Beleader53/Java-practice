public class Main {
    public static void main(String[] args) {
        Student student = new Student("Alex", 20, "SS-8492", 2.5);
        Teacher teacher = new Teacher("Marcus", 42, "Biology", 2000);

        student.displayInfo();
        teacher.displayInfo();
    }
}
