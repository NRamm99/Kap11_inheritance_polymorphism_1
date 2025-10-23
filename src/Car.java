public class Car extends Vehicle {
    public Car(String type, int maxSpeed) {
        super(type, maxSpeed);
    }

    public void honk(){
        System.out.println("Car honks");
    }

    @Override
    public void move() {
        System.out.println("Car is driving");
    }

    public void move(int speed) {
        System.out.println("Car is driving at " + speed + " km/h");
    }

    public final void printMaxSpeed(){
        System.out.println("Maximum speed: " + maxSpeed + " km/h");
    }

}
