public class Assignment1 {

    public static double footToMeter(double foot) {
        return 0.305 * foot;
    }

    public static double meterToFoot(double meter) {
        return 3.279 * meter;
    }

    public static void main(String[] args) {
        System.out.printf("%-10s%-10s | %-10s%-10s%n", "Feet", "Meters", "Meters", "Feet");
        double feet = 1.0;
        double meters = 20.0;

        for (int i = 0; i < 10; i++) {
            System.out.printf(
                "%-10.1f%-10.3f | %-10.1f%-10.3f%n",
                feet,
                footToMeter(feet),
                meters,
                meterToFoot(meters)
            );

            feet += 1.0;
            meters += 5.0;
        }
    }
}