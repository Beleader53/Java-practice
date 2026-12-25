public abstract class Vehicle implements Maintainable{
    String brand;
    double speed;

    public Vehicle(String brand, double speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public abstract void start();

    public void displayInfo(){
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}
