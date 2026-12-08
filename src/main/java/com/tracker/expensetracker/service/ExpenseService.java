package com.tracker.expensetracker.service;

import com.tracker.expensetracker.exception.ResourceNotFoundException;
import com.tracker.expensetracker.model.Expense;
import com.tracker.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    // Constructor Injection (Industry Best Practice)
    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public Expense addExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    public Expense getExpenseById(Long id) {
        return expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));
    }

    public List<Expense> getExpensesByCategory(String category) {
        return expenseRepository.findByCategoryIgnoreCase(category);
    }

    public Expense updateExpense(Long id, Expense updatedDetails) {
        Expense existingExpense = getExpenseById(id);
        existingExpense.setTitle(updatedDetails.getTitle());
        existingExpense.setAmount(updatedDetails.getAmount());
        existingExpense.setCategory(updatedDetails.getCategory());
        existingExpense.setDate(updatedDetails.getDate());
        return expenseRepository.save(existingExpense);
    }

    public void deleteExpense(Long id) {
        Expense existingExpense = getExpenseById(id);
        expenseRepository.delete(existingExpense);
    }

    public Map<String, Object> getExpenseSummary() {
        List<Expense> allExpenses = expenseRepository.findAll();

        // Using Java Streams to sum total spending
        double totalSpent = allExpenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        // Using Java Streams to group and sum spending by category
        Map<String, Double> categoryBreakdown = allExpenses.stream()
                .collect(Collectors.groupingBy(
                        expense -> expense.getCategory().toUpperCase(),
                        Collectors.summingDouble(Expense::getAmount)
                ));

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalExpensesCount", allExpenses.size());
        summary.put("totalAmountSpent", totalSpent);
        summary.put("spendingByCategory", categoryBreakdown);
        return summary;
    }
}