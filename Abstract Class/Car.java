public class Car extends Vehicle implements Insurable {

    public Car(String brand, double speed){
        super(brand, speed);
    }
    @Override 
    public void start(){
        System.out.println("Car Starting.");
    }

    @Override 
    public void service(){
        System.out.println("Car service.");
    }

    @Override 
    public void calculateInsurance(){
        System.out.println("Calculating insurance for a car");
    }
}
