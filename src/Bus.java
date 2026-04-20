class Bus extends Vehicle {
    public Bus(String brand, int capacity) {
        super(brand, capacity);
    }

    @Override
    public void accelerate() { currentSpeed += 5; System.out.println("Bus crawls to " + currentSpeed + " km/h."); }

    @Override
    public void stop() { currentSpeed = 0; System.out.println("Bus air-brakes engaged."); }

    @Override
    public void gas() { System.out.println("Filling bus with 200L of Diesel."); }

    @Override
    public void checkCapacity() {
        System.out.println("Bus " + brand + " capacity: " + capacity + " passengers.");
    }
}

