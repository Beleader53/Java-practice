public class Main {
    public static void main(String[] args) {
        Vehicle[] arrayVehicles = {
            new Car("Chiron", 112.5),
            new Motorcycle("Yamaha", 220),
            new Truck("Volvo", 102.4)
        };

        for (Vehicle vehicle : arrayVehicles) {
            vehicle.start();
            vehicle.displayInfo();
            vehicle.service();
        }
        Insurable[] insurableVehicles = {
            new Car("Chiron", 112.5),
            new Motorcycle("Yamaha", 220),
            new Truck("Volvo", 102.4)
        };

        for (Insurable vehicle : insurableVehicles) {
            vehicle.calculateInsurance();
        }
        
    }
}
