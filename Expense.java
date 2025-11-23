public class Expense {
    private double amount;
    private String date;
    private String category;
    private String description;

    public Expense(String description, String date, String category, double amount)
    {
        this.description = description;
        this.date = date;
        this.category = category;
        this.amount = amount;
    }
    public String getDate()
    {
        return date;
    }
    public double getAmount()
    {
        return amount;
    }
    public String getCategory()
    {
        return category;
    }
    public String getDescription()
    {
        return description;
    }
}
