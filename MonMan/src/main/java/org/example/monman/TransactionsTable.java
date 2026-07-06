package org.example.monman;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.sql.Timestamp;

    @Entity
    @Table(name = "transactions_table")
    public class TransactionsTable {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id_Transactions_table;

        @Column(nullable = false)
        private Long account_id;

        @Column(nullable = false, precision = 15, scale = 2)
        private BigDecimal amount;

        @Column(nullable = false, length = 100)
        private String category;

        @Column(length = 255)
        private String description;

        @Column(nullable = false)
        private Timestamp transaction_date = new Timestamp(System.currentTimeMillis());

        // Constructors
        public TransactionsTable() {}

        public TransactionsTable(Long account_id, BigDecimal amount, String category, String description) {
            this.account_id = account_id;
            this.amount = amount;
            this.category = category;
            this.description = description;
        }

        // Getters and setters
        public Long getId_Transaction_table() {
            return id_Transactions_table;
        }

        public void setId_Transaction_table(Long id_Transactions_table) {
            this.id_Transactions_table = id_Transactions_table;
        }

        public Long getAccount_id() {
            return account_id;
        }

        public void setAccount_id(Long account_id) {
            this.account_id = account_id;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public Timestamp getTransaction_date() {
            return transaction_date;
        }

        public void setTransaction_date(Timestamp transaction_date) {
            this.transaction_date = transaction_date;
        }
    }

