public class Main {

    public static void main(String[] args) {

        Driver driver1 = new Driver("Chris", "KZ12345");
        Driver driver2 = new Driver("Alex", "KZ67890");

        Vehicle car = new Car("Toyota", 2020, driver1, 4, "Petrol");
        Vehicle bike = new Motorcycle("Yamaha", 2018, driver1, false);
        Vehicle truck = new Truck("Volvo", 2015, driver2, 12.5, 6);

        Vehicle[] vehicles = { car, bike, truck };

        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].showDriver();
            vehicles[i].stopEngine();
            System.out.println("-----");
        }
    }
}
