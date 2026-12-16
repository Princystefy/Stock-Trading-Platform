import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class User {
    double balance = 10000;
    HashMap<String, Integer> portfolio = new HashMap<>();
}

class Transaction {
    String type;
    String stockName;
    int quantity;
    double amount;

    Transaction(String type, String stockName,
                int quantity, double amount) {
        this.type = type;
        this.stockName = stockName;
        this.quantity = quantity;
        this.amount = amount;
    }
}

public class StockTradingPlatform {

    static Scanner sc = new Scanner(System.in);
    static User user = new User();

    static ArrayList<Transaction> transactions = new ArrayList<>();
    static ArrayList<Double> portfolioHistory = new ArrayList<>();

    static Stock[] stocks = {
        new Stock("TCS", 3500),
        new Stock("INFOSYS", 1800),
        new Stock("WIPRO", 500)
    };

    static Stock findStock(String name) {
        for (Stock s : stocks) {
            if (s.name.equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    static void recordPortfolioValue() {
        double total = user.balance;

        for (String name : user.portfolio.keySet()) {
            Stock s = findStock(name);
            if (s != null) {
                total += s.price * user.portfolio.get(name);
            }
        }

        portfolioHistory.add(total);
    }

    static void displayMarketData() {
        System.out.println("\n--- MARKET DATA ---");

        for (Stock s : stocks) {
            System.out.println(s.name + " : Rs." + s.price);
        }
    }

    static void buyStock() {
        System.out.print("Enter stock name: ");
        String name = sc.next().toUpperCase();

        Stock s = findStock(name);

        if (s == null) {
            System.out.println("Stock not found!");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        double cost = s.price * quantity;

        if (cost <= user.balance) {
            user.balance -= cost;

            user.portfolio.put(name,
                user.portfolio.getOrDefault(name, 0) + quantity);

            transactions.add(new Transaction(
                "BUY", name, quantity, cost));

            System.out.println("Stock purchased successfully!");
            recordPortfolioValue();
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    static void sellStock() {
        System.out.print("Enter stock name: ");
        String name = sc.next().toUpperCase();

        Stock s = findStock(name);

        if (s == null) {
            System.out.println("Stock not found!");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        int owned = user.portfolio.getOrDefault(name, 0);

        if (owned >= quantity) {
            double amount = s.price * quantity;
            user.balance += amount;

            if (owned == quantity) {
                user.portfolio.remove(name);
            } else {
                user.portfolio.put(name, owned - quantity);
            }

            transactions.add(new Transaction(
                "SELL", name, quantity, amount));

            System.out.println("Stock sold successfully!");
            recordPortfolioValue();
        } else {
            System.out.println("Not enough stocks!");
        }
    }

    static void viewPortfolio() {
        System.out.println("\n--- MY PORTFOLIO ---");
        System.out.println("Available Balance: Rs." + user.balance);

        if (user.portfolio.isEmpty()) {
            System.out.println("No stocks available.");
        }

        for (String name : user.portfolio.keySet()) {
            System.out.println(name + " : "
                + user.portfolio.get(name) + " shares");
        }
    }

    static void viewTransactions() {
        System.out.println("\n--- TRANSACTION HISTORY ---");

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (Transaction t : transactions) {
            System.out.println(t.type + " " + t.stockName
                + " Quantity: " + t.quantity
                + " Amount: Rs." + t.amount);
        }
    }

    static void viewPortfolioPerformance() {
        System.out.println("\n--- PORTFOLIO PERFORMANCE ---");

        if (portfolioHistory.isEmpty()) {
            System.out.println("No portfolio history available.");
            return;
        }

        for (int i = 0; i < portfolioHistory.size(); i++) {
            System.out.println("Transaction " + (i + 1)
                + " : Rs." + portfolioHistory.get(i));
        }

        double total = portfolioHistory.get(
            portfolioHistory.size() - 1);

        System.out.println("--------------------------");
        System.out.println("Total Portfolio Value: Rs." + total);
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. Display Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions");
            System.out.println("6. View Portfolio Performance");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayMarketData();
                    break;

                case 2:
                    buyStock();
                    break;

                case 3:
                    sellStock();
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    viewTransactions();
                    break;

                case 6:
                    viewPortfolioPerformance();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}

