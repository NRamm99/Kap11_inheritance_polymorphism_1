import java.util.ArrayList;

public class Main {
    static ArrayList<Vehicle> vehicles = new ArrayList<>();
    static ArrayList<Instruments> instruments = new ArrayList<>();

    public static void main(String[] args) {
        clearConsole();
        System.out.println("\n\n---------- Constructors ----------");
        fillVehiclesArrayList();
        System.out.println("\n\n---------- Poly ----------");
        moveAllVehicles();
        System.out.println("\n\n---------- Overload ----------");
        moveWithSpeed(60, 70);
        System.out.println("\n\n---------- Down-casting ----------");
        Car v = new Car("Monster-truck", 120);
        v.honk();
        System.out.println("\n\n---------- protected and final modificator ----------");
        v.printMaxSpeed();

        Appliance washer = new WashingMachine();
        Appliance fridge = new Refrigerator();
        System.out.println("\n\n---------- abstract class ----------");
        washer.turnOn();
        washer.displayType();
        System.out.println();
        fridge.turnOn();
        fridge.displayType();

        Device myDevice = new SmartPhone();
        System.out.println("\n\n---------- Casting & instance of ----------");
        myDevice.turnOn();
        if (myDevice instanceof SmartPhone) {
            SmartPhone phone = (SmartPhone) myDevice;
            phone.browseInternet();
        } else {
            System.out.println("Device is not a smartphone!");
        }

        Device oldDevice = new Device();

        if (oldDevice instanceof SmartPhone) {
            ((SmartPhone) oldDevice).browseInternet();
        } else {
            System.out.println("Cannot browse internet - this is not a smartphone!");
        }

        System.out.println("\n\n---------- Arraylist and poly ----------");
        fillInstruments();
        for (Instruments instrument : instruments){
            instrument.play();
        }

    }

    private static void fillInstruments() {
        instruments.add(new Guitar());
        instruments.add(new Piano());
        instruments.add(new Guitar());
        instruments.add(new Piano());
        instruments.add(new Guitar());
        instruments.add(new Piano());
    }

    private static void moveWithSpeed(int speed1, int speed2) {
        vehicles.get(0).move(speed1);
        vehicles.get(9).move(speed2);

    }

    private static void moveAllVehicles() {
        for (Vehicle vehicle : vehicles) {
            vehicle.move();
        }
    }

    private static void fillVehiclesArrayList() {
        vehicles.add(new Car("Peugeot 107", 120));
        vehicles.add(new Car("Tesla Model 3", 250));
        vehicles.add(new Car("Volkswagen Golf", 180));
        vehicles.add(new Car("Ford Mustang", 240));
        vehicles.add(new Car("Toyota Corolla", 190));

        vehicles.add(new Bicycle("Mustang", 30));
        vehicles.add(new Bicycle("Crescent", 25));
        vehicles.add(new Bicycle("Trek FX 3", 32));
        vehicles.add(new Bicycle("Specialized Allez", 28));
        vehicles.add(new Bicycle("Cannondale Quick", 27));
    }

    private static void clearConsole() {
        for (int n = 0; n < 20; n++) {
            System.out.println();
        }
    }
}