import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("=== Expense Tracker ===");
            System.out.println("1. Add new expense");
            System.out.println("2. Generate HTML report");
            System.out.println("3. Clear HTML report");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter description: ");
                    String description = scanner.nextLine();
                    System.out.print("Enter amount: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    System.out.print("Enter category: ");
                    String category = scanner.nextLine();
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String date = scanner.nextLine();

                    Storage.saveExpense(description, amount, category, date);
                    break;

                case "2":
                    ReportGenerator.generateReport(Storage.loadExpenses());
                    System.out.println("Report generated as template.html!");
                    break;
                
                case "3":
                    ReportGenerator.clearTemplate();
                
                    ReportGenerator.clearExpenses();
                    break;

                case "4":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

            System.out.println(); 
        }

        scanner.close();
        System.out.println("Goodbye!");
    }
}
