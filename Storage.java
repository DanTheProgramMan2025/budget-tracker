import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Storage {

    public static void saveExpense(String description, double amount, String category, String date) {
        try {
            FileWriter writer = new FileWriter("expenses.txt", true); // append mode
            writer.write(description + "," + amount + "," + category + "," + date + "\n");
            writer.close();
            System.out.println("Saved!");
        } catch (IOException e) {
            System.err.println("Invalid entry or save was not complete");
            e.printStackTrace();
        }
    }

    public static ArrayList<Expense> loadExpenses() {
        ArrayList<Expense> expenses = new ArrayList<>();

        try {
            File file = new File("expenses.txt");
            if (!file.exists()) {
                return expenses; 
            }

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String description = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    String category = parts[2];
                    String date = parts[3];

                    Expense e = new Expense(description, date, category, amount);
                    expenses.add(e);
                }
            }
            sc.close();
        } catch (IOException e) {
            System.err.println("Error loading expenses!");
            e.printStackTrace();
        }

        return expenses;
    }
}
