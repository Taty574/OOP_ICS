class Sedan extends Vehicle implements Automobile {
    public Sedan(String brand, int capacity) {
        super(brand, capacity);
    }

    // Overriding from Vehicle
    @Override
    public void accelerate() {
        currentSpeed += 10;
        System.out.println("Sedan speed is now " + currentSpeed + " km/h.");
    }

    public void accelerate(int boost) {
        currentSpeed += (10 + boost);
        System.out.println("Sedan uses NITRO! Speed: " + currentSpeed + " km/h.");
    }

    @Override
    public void stop() { currentSpeed = 0; }

    @Override
    public void gas() { System.out.println("Standard refueling for Sedan."); }

    @Override
    public void checkCapacity() { System.out.println("Sedan trunk + cabin fits " + capacity + " units."); }

    // Overriding from Automobile
    @Override
    public void openTrunk() { System.out.println("Sedan trunk opened."); }

    @Override
    public void setClimateControl(int temp) { System.out.println("AC set to " + temp + " degrees."); }
}

