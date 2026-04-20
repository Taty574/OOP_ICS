public class Motorcycle extends Vehicle {
    public Motorcycle(String brand, int capacity) {
        super(brand, capacity);
    }

    @Override
    public void accelerate() { currentSpeed += 20; System.out.println("Motorcycle zips to " + currentSpeed + " km/h."); }

    @Override
    public void stop() { currentSpeed = 0; System.out.println("Motorcycle stopped."); }

    @Override
    public void gas() { System.out.println("Filling motorcycle tank."); }

    @Override
    public void checkCapacity() {
        System.out.println("Motorcycle " + brand + " can carry " + capacity + " person(s).");
    }
}



