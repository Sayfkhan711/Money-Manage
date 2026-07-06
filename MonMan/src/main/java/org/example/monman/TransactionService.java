package org.example.monman;
import java.math.BigDecimal;
import java.util.ArrayList;

import java.util.List;

class TransactionsService{

    public BigDecimal calculateTotalExpense(Long account_id) {
        // Retrieve all transactions for the specified account ID
        List<TransactionsTable> transactions = retrieveTransactions(account_id);

        // Calculate the total expense by summing up all transaction amounts
        BigDecimal totalExpense = new BigDecimal(0);
        for (TransactionsTable transaction : transactions) {
            totalExpense = totalExpense.add(transaction.getAmount());
        }

        return totalExpense;
    }

    private List<TransactionsTable> retrieveTransactions(Long account_id) {
        // Implement logic to retrieve transactions from database
        // For demonstration purposes, assume a list of transactions is retrieved
        List<TransactionsTable> transactions = new ArrayList<>();
        transactions.add(new TransactionsTable(account_id, BigDecimal.valueOf(100.00), "Food", "Groceries"));
        transactions.add(new TransactionsTable(account_id, BigDecimal.valueOf(200.00), "Transportation", "Fuel"));

        // ...

        return transactions;
    }
}

