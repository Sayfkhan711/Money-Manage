package org.example.monman;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

    @Entity
    @Table(name = "accounts_table")
    public class AccountsTable {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id_Accounts_table;

        @Column(nullable = false)
        private Long user_id;

        @Column(nullable = false, length = 100)
        private String account_name;

        @Column(nullable = false, length = 45)
        @Enumerated(EnumType.STRING)
        private AccountType account_type; // Use the enum here

        @Column(nullable = false, precision = 15, scale = 2)
        private BigDecimal balance = new BigDecimal("0.00");

        @Column(nullable = false, length = 45)
        private String currency;

        // Constructors
        public AccountsTable() {}

        public AccountsTable(Long user_id, String account_name, AccountType account_type, BigDecimal balance, String currency) {
            this.user_id = user_id;
            this.account_name = account_name;
            this.account_type = account_type;
            this.balance = balance;
            this.currency = currency;
        }

        // Getters and setters
        public Long getId_Accounts_table() {
            return id_Accounts_table;
        }

        public void setId_Accounts_table(Long id_Accounts_table) {
            this.id_Accounts_table = id_Accounts_table;
        }

        public Long getUser_id() {
            return user_id;
        }

        public void setUser_id(Long user_id) {
            this.user_id = user_id;
        }

        public String getAccount_name() {
            return account_name;
        }

        public void setAccount_name(String account_name) {
            this.account_name = account_name;
        }

        public AccountType getAccount_type() {
            return account_type;
        }

        public void setAccount_type(AccountType account_type) {
            this.account_type = account_type;
        }

        public BigDecimal getBalance() {
            return balance;
        }

        public void setBalance(BigDecimal balance) {
            this.balance = balance;
        }

        public String getCurrency() {
            return currency;
        }

        public void setCurrency(String currency) {
            this.currency = currency;
        }
}
