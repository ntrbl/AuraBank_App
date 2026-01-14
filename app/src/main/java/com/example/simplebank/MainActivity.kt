package com.example.simplebank

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var bankAccount: BankAccount

    private lateinit var tvBalance: TextView
    private lateinit var tvStatus: TextView
    private lateinit var etAmount: EditText
    private lateinit var layoutSetup: LinearLayout
    private lateinit var layoutTransactions: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize view components
        tvBalance = findViewById(R.id.tvBalance)
        tvStatus = findViewById(R.id.tvStatus)
        etAmount = findViewById(R.id.etAmount)
        layoutSetup = findViewById(R.id.layoutSetup)
        layoutTransactions = findViewById(R.id.layoutTransactions)

        val etInitialAmount: EditText = findViewById(R.id.etInitialAmount)
        val btnSetBalance: Button = findViewById(R.id.btnSetBalance)
        val btnDeposit: Button = findViewById(R.id.btnDeposit)
        val btnWithdraw: Button = findViewById(R.id.btnWithdraw)
        val btnExit: LinearLayout = findViewById(R.id.btnExit)

        // Setup Listener
        btnSetBalance.setOnClickListener {
            val inputStr = etInitialAmount.text.toString()
            val initialBal = inputStr.toDoubleOrNull()

            if (initialBal != null && initialBal >= 0) {
                initializeSystem(initialBal)
            } else {
                showFeedback("Invalid starting balance.", Color.RED)
            }
        }

        // Transaction Listeners
        btnDeposit.setOnClickListener { executeTransaction(isDeposit = true) }
        btnWithdraw.setOnClickListener { executeTransaction(isDeposit = false) }

        // Exit Listener
        // Creative "Logout" Logic
        btnExit.setOnClickListener {
            // 1. Create intent to go BACK to Welcome Page
            val intent = Intent(this, WelcomeActivity::class.java)

            // 2. Clear the "Back Stack" so user can't click 'Back' to get into the account again
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
        }
    }

    private fun initializeSystem(startBalance: Double) {
        bankAccount = BankAccount(startBalance)

        layoutSetup.visibility = View.GONE
        layoutTransactions.visibility = View.VISIBLE

        updateBalanceDisplay()
        showFeedback("Account active.", Color.DKGRAY)
    }

    private fun executeTransaction(isDeposit: Boolean) {
        val amountStr = etAmount.text.toString()
        val amount = amountStr.toDoubleOrNull()

        if (amount == null || amount <= 0) {
            showFeedback("Please enter a valid amount.", Color.RED)
            return
        }

        if (isDeposit) {
            bankAccount.deposit(amount)
            finalizeSuccess("Deposited")
        } else {
            val isSuccess = bankAccount.withdraw(amount)
            if (isSuccess) {
                finalizeSuccess("Withdrew")
            } else {
                showFeedback("Insufficient funds!", Color.RED)
            }
        }
    }

    private fun finalizeSuccess(action: String) {
        updateBalanceDisplay()
        etAmount.text.clear()
        showFeedback("Success: $action.", Color.parseColor("#00B894"))
    }

    private fun updateBalanceDisplay() {
        val currentBal = bankAccount.getBalance()
        // Use standard "RM" formatting
        val formatted = String.format("RM %.2f", currentBal)
        tvBalance.text = formatted
    }

    private fun showFeedback(message: String, color: Int) {
        tvStatus.text = message
        tvStatus.setTextColor(color)
    }
}