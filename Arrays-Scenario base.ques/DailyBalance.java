import java.util.Arrays;

public class DailyBalance {

    public static double[] computeDailyBalances(
            double initialCapital, double[] factors) {

        // Copy the original array
        double[] balances = Arrays.copyOf(factors, factors.length);

        // Validate input values
        if (!Double.isFinite(initialCapital) ||
            !Arrays.stream(balances).allMatch(Double::isFinite)) {

            throw new IllegalArgumentException("Invalid values");
        }

        // Calculate cumulative multiplication
        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        // Multiply each result by initial capital
        for (int i = 0; i < balances.length; i++) {
            balances[i] = balances[i] * initialCapital;
        }

        // Validate calculated balances
        if (!Arrays.stream(balances).allMatch(Double::isFinite)) {
            throw new ArithmeticException("Balance overflow");
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 10000;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(initialCapital, factors);

        System.out.println("Daily Balances: " +
                Arrays.toString(result));
    }
}