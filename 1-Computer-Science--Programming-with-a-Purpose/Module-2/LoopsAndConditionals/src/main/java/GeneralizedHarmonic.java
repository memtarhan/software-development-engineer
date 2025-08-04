public class GeneralizedHarmonic {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        int r = Integer.parseInt(args[1]);

        double total = 0.0;
        for (int i = 1; i <= n; i++) {
            int powered = calculatePower(i, r);
            double result = (double) 1 / powered;
            total += result;
        }

        System.out.println(total);
    }

    private static int calculatePower(int number, int power) {
        int result = number;
        for (int i = 1; i < power; i++) {
            result = result * number;
        }

        return result;
    }
}
