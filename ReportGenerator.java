import java.io.*;
import java.util.ArrayList;

public class ReportGenerator {
    public static void clearExpenses()
    {
        try
        {
            FileWriter writer = new FileWriter("expenses.txt");
            writer.write("");
            writer.close();
            System.out.println("expenses.txt has been cleared");
        }
        catch(IOException e)
        {
            System.err.println("Error in clearing expenses.txt");
            e.printStackTrace();
        }
    }
    public static void clearTemplate()
    {
        try
        {
            FileWriter writer = new FileWriter("template.html");
            writer.write("");
            writer.close();
            System.out.println("template.html has been cleared");
            
        }
        catch(IOException e)
        {
            System.err.println("Error in clearing template.html");
            e.printStackTrace();
        }
    }
    public static void generateReport(ArrayList<Expense> expenses) {
        try {
            FileWriter writer = new FileWriter("template.html");

            writer.write("<!DOCTYPE html>\n<html>\n<head>\n");
            writer.write("<meta charset='UTF-8'>\n");
            writer.write("<title>Expense Report</title>\n");

            writer.write("<style>\n");
            writer.write("body { font-family: Arial, sans-serif; padding: 20px; background-color: #f0f0f0; }\n");
            writer.write("h1 { color: #333; }\n");
            writer.write("table { width: 100%; border-collapse: collapse; margin-top: 20px; }\n");
            writer.write("th, td { border: 1px solid #999; padding: 10px; text-align: left; }\n");
            writer.write("th { background-color: #555; color: white; }\n");
            writer.write("tr:nth-child(even) { background-color: #eee; }\n");
            writer.write("</style>\n");

            writer.write("</head>\n<body>\n");
            writer.write("<h1>Expense Report</h1>\n");

            writer.write("<table>\n");
            writer.write("<tr><th>Description</th><th>Amount</th><th>Category</th><th>Date</th></tr>\n");

            double total = 0;

            for (Expense e : expenses) {
                writer.write("<tr>");
                writer.write("<td>" + e.getDescription() + "</td>");
                writer.write("<td>$" + e.getAmount() + "</td>");
                writer.write("<td>" + e.getCategory() + "</td>");
                writer.write("<td>" + e.getDate() + "</td>");
                writer.write("</tr>\n");
                total += e.getAmount();
            }

            writer.write("<tr>");
            writer.write("<td><strong>Total</strong></td>");
            writer.write("<td><strong>$" + total + "</strong></td>");
            writer.write("<td></td><td></td>");
            writer.write("</tr>\n");

  
            writer.write("</table>\n");
            writer.write("</body>\n</html>");

            writer.close();
            System.out.println("Report generated: template.html");

        } catch (IOException e) {
            System.err.println("Error generating report");
            e.printStackTrace();
        }
    }

}
