import java.util.HashMap;
import java.util.Scanner;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Stock> market = new HashMap<>();
        market.put("AAPL", new Stock("Apple", 200));
        market.put("TSLA", new Stock("Tesla", 300));
        market.put("GOOG", new Stock("Google", 150));

        double balance = 10000;

        while (true) {

            System.out.println("\nBalance: $" + balance);
            System.out.println("Available Stocks:");

            for (String key : market.keySet()) {
                Stock s = market.get(key);
                System.out.println(key + " - " +
                        s.name + " : $" + s.price);
            }

            System.out.println("1.Buy");
            System.out.println("2.Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter stock symbol: ");
                String symbol = sc.next();

                System.out.print("Quantity: ");
                int qty = sc.nextInt();

                if (market.containsKey(symbol)) {

                    double cost =
                            market.get(symbol).price * qty;

                    if (cost <= balance) {
                        balance -= cost;
                        System.out.println(
                                "Stock purchased successfully");
                    } else {
                        System.out.println(
                                "Insufficient balance");
                    }

                } else {
                    System.out.println("Invalid stock");
                }

            } else {
                break;
            }
        }
    }
}