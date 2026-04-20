public class Main {
    public static void main(String[] args) {
        //instance of Sedan
        Sedan mySedan = new Sedan("Honda Civic", 5);

        System.out.println("Testing Overriding");
        mySedan.accelerate();

        System.out.println("\nTesting Overloading");
        mySedan.accelerate(50);

        System.out.println("\nTesting checkCapacity");
        mySedan.checkCapacity();

        System.out.println("\nTesting Interface Method");
        mySedan.setClimateControl(22);
    }
}
