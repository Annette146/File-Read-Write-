package com.finance.tracker;

import com.mongodb.client.*;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PersonalFinanceTracker {
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";  // Update if using remote MongoDB
    private static final String DATABASE_NAME = "finance_tracker";
    private static final String COLLECTION_NAME = "transactions";

    private MongoCollection<Document> collection;

    public PersonalFinanceTracker() {
        MongoClient mongoClient = MongoClients.create(CONNECTION_STRING);
        MongoDatabase database = mongoClient.getDatabase(DATABASE_NAME);
        collection = database.getCollection(COLLECTION_NAME);
    }

    public void addTransaction(String date, String description, double amount, String type) {
        Document transaction = new Document("date", date)
                .append("description", description)
                .append("amount", amount)
                .append("type", type);
        collection.insertOne(transaction);
        System.out.println("Transaction added successfully.");
    }

    public List<Document> getAllTransactions() {
        List<Document> transactions = new ArrayList<>();
        for (Document doc : collection.find()) {
            transactions.add(doc);
        }
        return transactions;
    }

    public double calculateBalance() {
        return calculateBalance(getAllTransactions());
    }

    public static double calculateBalance(List<Document> transactions) {
        double balance = 0.0;
        for (Document transaction : transactions) {
            double amount = transaction.getDouble("amount");
            String type = transaction.getString("type");
            if ("income".equalsIgnoreCase(type)) {
                balance += amount;
            } else if ("expense".equalsIgnoreCase(type)) {
                balance -= amount;
            }
        }
        return balance;
    }

    public void displayTransactions() {
        List<Document> transactions = getAllTransactions();
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        System.out.println("Transactions:");
        for (Document transaction : transactions) {
            System.out.printf("Date: %s, Description: %s, Amount: %.2f, Type: %s%n",
                    transaction.getString("date"),
                    transaction.getString("description"),
                    transaction.getDouble("amount"),
                    transaction.getString("type"));
        }
    }

    public static void main(String[] args) {
        PersonalFinanceTracker tracker = new PersonalFinanceTracker();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nPersonal Finance Tracker");
            System.out.println("1. Add Transaction");
            System.out.println("2. View Transactions");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String date = scanner.nextLine();
                    System.out.print("Enter description: ");
                    String description = scanner.nextLine();
                    System.out.print("Enter amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();  // Consume newline
                    System.out.print("Enter type (income/expense): ");
                    String type = scanner.nextLine();
                    tracker.addTransaction(date, description, amount, type);
                    break;
                case 2:
                    tracker.displayTransactions();
                    break;
                case 3:
                    System.out.printf("Current Balance: %.2f%n", tracker.calculateBalance());
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
        System.out.println("Exiting...");
    }
}
