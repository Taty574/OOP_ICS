class SportsCar extends Vehicle implements Automobile {
    public SportsCar(String brand, int capacity) { super(brand, capacity); }

    @Override
    public void accelerate() { currentSpeed += 40; }
    @Override
    public void stop() { currentSpeed = 0; }
    @Override
    public void gas() { System.out.println("High-octane fuel only."); }
    @Override
    public void checkCapacity() { System.out.println("Sports car limited to " + capacity + " seats."); }
    @Override
    public void openTrunk() { System.out.println("Minimal trunk space opened."); }
    @Override
    public void setClimateControl(int temp) { System.out.println("Racing cooling system active."); }
}
