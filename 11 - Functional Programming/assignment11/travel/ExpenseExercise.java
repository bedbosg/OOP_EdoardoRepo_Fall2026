package assignment11.travel;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

class Expense {
    private String description;
    private double amount;
    private String currency;

    Expense(String description, double amount, String currency) {
        this.description = description;
        this.amount = amount;
        this.currency = currency;
    }

    void convert(String newCurrency, double rate) {
        amount = amount * rate;
        currency = newCurrency;
    }

    double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return String.format("%-10s %8.2f %s", description, amount, currency);
    }
}

public class ExpenseExercise {

    // Exchange rates of the day: how much 1 CHF is worth in each currency
    static final Map<String, Double> RATES = Map.of("CHF", 1.0, "EUR", 1.05, "GBP", 0.90);

    // All expenses are paid in CHF: a converter turns them into another currency
    static Consumer<Expense> converterTo(String currency) {
        double rate = RATES.get(currency);
        return expense -> expense.convert(currency, rate);
    }

    static List<Expense> convertAll(List<Expense> expenses, Consumer<Expense> converter) {
        List<Expense> result = new ArrayList<>();
        for (Expense expense : expenses) {
            converter.accept(expense);
            result.add(expense);
        }
        return result;
    }

    static double total(List<Expense> expenses) {
        double total = 0;
        for (Expense expense : expenses) {
            total = total + expense.getAmount();
        }
        return total;
    }

    static void printStatement(String title, List<Expense> expenses) {
        System.out.println(title);
        for (Expense expense : expenses) {
            System.out.println("  " + expense);
        }
        System.out.printf("  %-10s %8.2f%n%n", "Total", total(expenses));
    }

    public static void main(String[] args) {
        // Expenses of three friends on a weekend, all paid in CHF
        List<Expense> expenses = List.of(
                new Expense("Hotel", 360, "CHF"),
                new Expense("Dinner", 150, "CHF"),
                new Expense("Train", 90, "CHF"),
                new Expense("Boat trip", 60, "CHF"));

        printStatement("Expenses", expenses);

        // Each traveller reads the expenses in their own currency
        printStatement("Giulia", convertAll(expenses, converterTo("EUR")));
        printStatement("Tom", convertAll(expenses, converterTo("GBP")));
        printStatement("Lea", convertAll(expenses, converterTo("CHF")));

        // Settlement: the expenses are split among the three travellers
        System.out.printf("Share per person: %.2f CHF%n", total(expenses) / 3);
    }
}