public class Motorcycle extends Vehicle implements Insurable {
    
    public Motorcycle(String brand, double speed){
        super(brand, speed);
    }
    @Override 
    public void start(){
        System.out.println("Motorcycle Starting.");
    }

    @Override 
    public void service(){
        System.out.println("Motorcycle service.");
    }

    @Override 
    public void calculateInsurance(){
        System.out.println("Calculating insurance for a Motorcycle");
    }
}
