import java.util.Scanner;

public class StepCounter {

    public static double stepsToMiles(int steps) throws Exception {
        if (steps < 0) {
            throw new Exception("Exception: Negative step count entered.");
        }

        return steps / 2000.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int steps;

        steps = sc.nextInt();

        try {
            double miles = stepsToMiles(steps);
            System.out.printf("%.2f", miles);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}