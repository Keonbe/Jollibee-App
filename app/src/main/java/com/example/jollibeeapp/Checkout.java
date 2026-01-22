package com.example.jollibeeapp;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Checkout extends AppCompatActivity {

    private TextView tvSubtotal, tvVAT, tvTotalAmount, tvCustomerName, tvDateTime;
    private LinearLayout orderItemsContainer;
    private Button btnConfirmOrder;

    private List<TransactionView.CartItem> cartItems;
    private double subtotal;
    private double vat;
    private double totalAmount;
    private String customerName;
    private String username;

    private DataHelper dataHelper;
    private Computation computation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_checkout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dataHelper = new DataHelper(this);
        computation = new Computation();

        initializeViews();
        getIntentData();
        performCalculations();
        displayOrderSummary();
        setupButtonListeners();
    }

    private void initializeViews() {
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvVAT = findViewById(R.id.tvVAT);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        tvCustomerName = findViewById(R.id.tvCustomerName);
        tvDateTime = findViewById(R.id.tvDateTime);
        orderItemsContainer = findViewById(R.id.order_items_container); // Make sure this ID exists in your layout
        btnConfirmOrder = findViewById(R.id.btnConfirmOrder);
    }

    private void getIntentData() {
        cartItems = (ArrayList<TransactionView.CartItem>) getIntent().getSerializableExtra("CART_ITEMS");

        // **CRITICAL FIX**: Receive username from TransactionView intent
        username = getIntent().getStringExtra("USERNAME");
        if (username == null || username.isEmpty()) {
            Toast.makeText(this, "ERROR: Logged-in user could not be identified.", Toast.LENGTH_LONG).show();
            finish(); // Go back if user is not found
            return;
        }

        // Get customer name from database using the correct username
        customerName = dataHelper.getCustomerName(username);
        if (customerName == null || customerName.trim().isEmpty()) {
            customerName = "Valued Customer"; // Fallback
        }
    }

    private void performCalculations() {
        if (cartItems != null && !cartItems.isEmpty()) {
            subtotal = computation.calculateSubtotal(cartItems);
        }
        vat = computation.calculateVAT(subtotal);
        totalAmount = computation.calculateTotal(subtotal, vat);
    }

    private void displayOrderSummary() {
        if (orderItemsContainer != null) {
            orderItemsContainer.removeAllViews();
        }

        if (cartItems != null) {
            for (TransactionView.CartItem item : cartItems) {
                addOrderItemToLayout(item);
            }
        }

        tvSubtotal.setText(computation.formatCurrency(subtotal));
        tvVAT.setText(computation.formatCurrency(vat));
        tvTotalAmount.setText(computation.formatCurrency(totalAmount));
        tvCustomerName.setText(customerName);

        String currentDateTime = new SimpleDateFormat("MMM dd, yyyy hh:mm a", Locale.getDefault()).format(new Date());
        tvDateTime.setText(currentDateTime);
    }

    private void addOrderItemToLayout(TransactionView.CartItem item) {
        if (orderItemsContainer == null || item.quantity <= 0) return;

        LinearLayout itemLayout = new LinearLayout(this);
        itemLayout.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        itemLayout.setOrientation(LinearLayout.HORIZONTAL);
        itemLayout.setPadding(0, 0, 0, 8);

        TextView tvItemName = new TextView(this);
        tvItemName.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        tvItemName.setText(item.quantity + "x " + item.productName);
        tvItemName.setTextSize(16);
        tvItemName.setTextColor(getResources().getColor(android.R.color.darker_gray));

        TextView tvItemPrice = new TextView(this);
        tvItemPrice.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        tvItemPrice.setText(computation.formatCurrency(item.total));
        tvItemPrice.setTextSize(16);
        tvItemPrice.setTextColor(getResources().getColor(android.R.color.darker_gray));

        itemLayout.addView(tvItemName);
        itemLayout.addView(tvItemPrice);
        orderItemsContainer.addView(itemLayout);
    }

    private void setupButtonListeners() {
        Button btnBackToOrder = findViewById(R.id.btnBackToOrder);
        btnBackToOrder.setOnClickListener(v -> finish()); // Go back to the previous activity

        btnConfirmOrder.setOnClickListener(v -> confirmOrder());
    }

    private void confirmOrder() {
        if (username == null || cartItems == null || cartItems.isEmpty()) {
            showConfirmationDialog("Error", "Cannot process order. Missing user or items.");
            return;
        }

        // Save the purchase to the database under the correct user
        boolean success = dataHelper.savePurchase(username, totalAmount);

        if (success) {
            showConfirmationDialog("Order Confirmed!", "Thank you for your order, " + customerName + "!");
        } else {
            showConfirmationDialog("Error", "Failed to save your order. Please try again.");
        }
    }

    private void showConfirmationDialog(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setCancelable(false);
        builder.setPositiveButton("OK", (dialog, which) -> {
            // Go back to the main ordering screen
            Intent intent = new Intent(Checkout.this, TransactionView.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            intent.putExtra("USERNAME", username); // Pass username back to keep session active
            startActivity(intent);
            finish();
        });
        builder.show();
    }

    public void OnClickBackToOrder(View view) {
        Intent intent = new Intent(this, TransactionView.class);
        startActivity(intent);
    }
}
