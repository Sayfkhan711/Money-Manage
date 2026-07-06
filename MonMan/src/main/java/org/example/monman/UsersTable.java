package org.example.monman;

import jakarta.persistence.*;


@Entity
@Table(name = "users_table")

public class UsersTable {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id_Users_table;

        @Column(unique = true, nullable = false)
        private String email;

        @Column(nullable = false)
        private String password_hash; // Use BCryptPasswordEncoder for secure storage

        @Column(nullable = false)
        private String currency;

        // Getters and setters
        public Long getId_Users_table() {
            return id_Users_table;
        }

        public void setId_Users_table(Long id_Users_table) {
            this.id_Users_table = id_Users_table;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword_hash() {
            return password_hash;
        }

        public void setPassword_hash(String password_hash) {
            this.password_hash = password_hash; // Store hash, not the actual password
        }

        public String getCurrency() {
            return currency;
        }

        public void setCurrency(String currency) {
            this.currency = currency;
        }
    }

