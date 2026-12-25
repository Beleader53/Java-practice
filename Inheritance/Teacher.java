public class Teacher extends Person {
    String subject;
    double salary;

    public Teacher(
        String name, int age, String subject, double salary
    ){
        super(name, age);
        this.subject = subject;
        this.salary = salary;
    }

    public void setSalary(double salary) {
        if (salary>= 0){
            this.salary = salary;
        } else {
            System.out.println("Salary should be greater than 0.");
        }
    }

    @Override 
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Subject: " + subject);
        System.out.println("Salary: " + salary);
    }
}
