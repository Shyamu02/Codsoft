import java.util.*;

public class MoneyExchange {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        Map<String, Double> fxRates = new HashMap<>();
        fxRates.put("USD", 1.0);
        fxRates.put("INR", 83.0);
        fxRates.put("EUR", 0.92);
        fxRates.put("GBP", 0.79);
        fxRates.put("JPY", 147.0);

        System.out.println("Currencies supported:");
        for (String code : fxRates.keySet()) {
            System.out.print(code + " ");
        }
        System.out.println();

        System.out.print("Source currency code: ");
        String source = reader.next().trim().toUpperCase();

        System.out.print("Destination currency code: ");
        String destination = reader.next().trim().toUpperCase();

        if (!fxRates.containsKey(source) || !fxRates.containsKey(destination)) {
            System.out.println("Currency not recognized! Exiting.");
            reader.close();
            return;
        }

        System.out.print("Enter the amount in " + source + ": ");
        double origAmount = reader.nextDouble();

        double resultAmount = origAmount * fxRates.get(destination) / fxRates.get(source);

        System.out.println("\n--- Conversion Output ---");
        System.out.printf("%.2f %s is equivalent to %.2f %s\n", origAmount, source, resultAmount, destination);

        reader.close();
    }
}

