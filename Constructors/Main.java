public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Alex", 21, 38463, 3.8);
        Student s2 = new Student("John", 19, 82964, 2.7);
        Student s3 = new Student("Sara", 20, 94987, 1.5);

        Student.displayStudentInfo(s1);
        Student.displayStudentInfo(s2);
        Student.displayStudentInfo(s3);

        s3.setGpa(2.4);
        s2.setGpa(6);

        Student.displayStudentInfo(s1);
        Student.displayStudentInfo(s2);
        Student.displayStudentInfo(s3);

    }
}
