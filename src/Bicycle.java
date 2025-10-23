public class Bicycle extends Vehicle {

    public Bicycle(String type, int maxSpeed) {
        super(type, maxSpeed);
    }

    @Override
    public void move() {
        System.out.println("Bicycle is pedaling");
    }

    public void move(int speed) {
        System.out.println("Bicycle is pedaling at " + speed + " km/h");
    }
}
