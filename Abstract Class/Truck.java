public class Truck extends Vehicle implements Insurable {
    
    public Truck(String brand, double speed){
        super(brand, speed);
    }
    @Override 
    public void start(){
        System.out.println("Truck Starting.");
    }

    @Override 
    public void service(){
        System.out.println("Truck service.");
    }

    @Override 
    public void calculateInsurance(){
        System.out.println("Calculating insurance for a Truck");
    }
}
