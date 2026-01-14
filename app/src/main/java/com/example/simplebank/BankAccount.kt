package com.example.simplebank

/**
 * Encapsulates the core business logic for bank operations.
 * Operates independently of the user interface to ensure modularity.
 */
class BankAccount(private var balance: Double = 0.0) {

    /**
     * Returns the current balance state.
     */
    fun getBalance(): Double {
        return balance
    }

    /**
     * Increases the balance.
     * Includes validation to reject non-positive amounts.
     */
    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
        }
    }

    /**
     * Decreases the balance if sufficient funds exist.
     * @return Boolean indicating if the transaction succeeded.
     */
    fun withdraw(amount: Double): Boolean {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            return true
        }
        return false
    }
}