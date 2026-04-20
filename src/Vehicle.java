public abstract class Vehicle {
    public String brand;
    public int currentSpeed;
    public int capacity;

    public Vehicle(String brand,int capacity){
        this.brand=brand;
        this.capacity=capacity;
        this.currentSpeed=0;

    }
    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();
    public abstract void checkCapacity();
}
