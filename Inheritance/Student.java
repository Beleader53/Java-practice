public class Student extends Person{
    String studentId;
    double gpa;

    public Student(
        String name, int age, String studentId, double gpa
    ) {
        super(name, age);
        this.studentId = studentId;
        setGpa(gpa);
    }

    public void setGpa(double gpa){
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA value. It must be between 0.0 and 4.0.");
        }
    }

    @Override 
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Student ID: " + studentId);
        System.out.println("GPA: " + gpa);
    }

    
}
