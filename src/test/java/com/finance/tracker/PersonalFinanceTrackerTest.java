package com.finance.tracker;

import org.bson.Document;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonalFinanceTrackerTest {

    @Test
    public void testCalculateBalance_WithIncomeAndExpense() {
        List<Document> transactions = Arrays.asList(
            new Document("amount", 1000.0).append("type", "income"),
            new Document("amount", 250.0).append("type", "expense"),
            new Document("amount", 50.0).append("type", "expense")
        );
        double balance = PersonalFinanceTracker.calculateBalance(transactions);
        assertEquals(700.0, balance, 0.001);
    }

    @Test
    public void testCalculateBalance_WithOnlyIncome() {
        List<Document> transactions = Arrays.asList(
            new Document("amount", 500.0).append("type", "income"),
            new Document("amount", 300.0).append("type", "income")
        );
        double balance = PersonalFinanceTracker.calculateBalance(transactions);
        assertEquals(800.0, balance, 0.001);
    }

    @Test
    public void testCalculateBalance_WithOnlyExpense() {
        List<Document> transactions = Arrays.asList(
            new Document("amount", 100.0).append("type", "expense"),
            new Document("amount", 20.0).append("type", "expense")
        );
        double balance = PersonalFinanceTracker.calculateBalance(transactions);
        assertEquals(-120.0, balance, 0.001);
    }

    @Test
    public void testCalculateBalance_EmptyList() {
        List<Document> transactions = Collections.emptyList();
        double balance = PersonalFinanceTracker.calculateBalance(transactions);
        assertEquals(0.0, balance, 0.001);
    }
}
