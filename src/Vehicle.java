public class Vehicle {
    String type;
    protected int maxSpeed;

    public Vehicle (String type, int maxSpeed){
        this.type = type;
        this.maxSpeed = maxSpeed;
        System.out.println("Vehicle type: " + type);
    }

    public void move() {
        System.out.println("Vehicle is moving");
    }

    public void move(int speed){
        System.out.println("Vehicle (" + type + ") is moving at " + speed + " km/h");
    }

    public String getType(){
        return type;
    }

    public final void display() {
        System.out.println("Max speed for this vehicle: " + maxSpeed + " km/h");
    }

}
