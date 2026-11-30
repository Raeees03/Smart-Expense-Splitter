package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Expense {
    private final String expenseId;
    private final String description;
    private final double totalAmount;
    private final User paidBy;
    private final SplitType splitType;
    private final List<Split> splits;
    private final LocalDateTime createdAt;

    public Expense(String expenseId, String description, double totalAmount,
                   User paidBy, SplitType splitType, List<Split> splits) {
        this.expenseId = expenseId;
        this.description = description;
        this.totalAmount = totalAmount;
        this.paidBy = paidBy;
        this.splitType = splitType;
        this.splits = splits;
        this.createdAt = LocalDateTime.now();
    }

    public String getExpenseId() {
        return expenseId;
    }

    public String getDescription() {
        return description;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public User getPaidBy() {
        return paidBy;
    }

    public SplitType getSplitType() {
        return splitType;
    }

    public List<Split> getSplits() {
        return splits;
    }

    public String getFormattedTimestamp() {
        return createdAt.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm"));
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - ₹%.2f paid by %s (%s)",
                getFormattedTimestamp(), description, totalAmount, paidBy.getName(), splitType);
    }
}