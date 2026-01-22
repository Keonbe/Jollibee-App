package com.example.jollibeeapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TransactionView extends AppCompatActivity {

    // Cart item class to store product info and quantity
    public static class CartItem implements Serializable {
        public String productName;
        public double price;
        public int quantity;
        public double total;

        public CartItem(String productName, double price, int quantity) {
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
            this.total = price * quantity;
        }
    }

    private List<CartItem> cartItems = new ArrayList<>();
    double subtotal = 0.0;
    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_transaction_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get username from MainActivity intent
        username = getIntent().getStringExtra("USERNAME");

        // Setup all add to order buttons
        setupAddToOrderButtons();
    }

    private void setupAddToOrderButtons() {
        int[] buttonIds = {
                R.id.btnAddProduct1, R.id.btnAddProduct2, R.id.btnAddProduct3,
                R.id.btnAddProduct4, R.id.btnAddProduct5, R.id.btnAddProduct6,
                R.id.btnAddProduct7, R.id.btnAddProduct8, R.id.btnAddProduct9,
                R.id.btnAddProduct10, R.id.btnAddProduct11, R.id.btnAddProduct12
        };

        String[] productNames = {
                "Chickenjoy", "Spicy Chickenjoy", "Chicken Bucket",
                "Yumburger", "Cheesy Yumburger", "Jolly Hotdog",
                "Jolly Spaghetti", "Palabok", "Burger Steak",
                "Peach Mango Pie", "Sundae", "Soda Float"
        };

        double[] productPrices = {
                99.00, 105.00, 549.00,
                45.00, 65.00, 60.00,
                75.00, 85.00, 89.00,
                35.00, 30.00, 40.00
        };

        for (int i = 0; i < buttonIds.length; i++) {
            final String productName = productNames[i];
            final double productPrice = productPrices[i];
            Button button = findViewById(buttonIds[i]);
            if (button != null) {
                button.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        addToCart(productName, productPrice);
                    }
                });
            }
        }
    }

    private void addToCart(String productName, double price) {
        boolean itemExists = false; // Check if item already exists in cart
        for (CartItem item : cartItems) {
            if (item.productName.equals(productName)) {
                item.quantity++;
                item.total = item.price * item.quantity;
                itemExists = true;
                break;
            }
        }

        if (!itemExists) {
            cartItems.add(new CartItem(productName, price, 1)); // If item doesn't exist, add new item
        }

        subtotal += price; // Update subtotal

        String message = productName + " added to cart!"; // Show confirmation message
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    public void OnClickLogoutUser(View view) {
        cartItems.clear(); // Clear cart
        subtotal = 0.0;

        Intent intent = new Intent(this, MainActivity.class); // Navigate back to login
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    public void OnClickCheckout(View view) {
        if (cartItems.isEmpty()) {
            Toast.makeText(this, "Please add items to your cart first!", Toast.LENGTH_LONG).show(); // Check if cart has items
            return;
        }

        Intent intent = new Intent(this, Checkout.class); // Pass data to checkout activity
        intent.putExtra("CART_ITEMS", (Serializable) new ArrayList<>(cartItems));
        intent.putExtra("SUBTOTAL", subtotal);
        intent.putExtra("USERNAME", username); // Pass username to Checkout
        startActivity(intent);
    }

    public void OnClickCart(View view) {
        if (cartItems.isEmpty()) {
            Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show(); // Show cart summary in a toast
        } else {
            StringBuilder summary = new StringBuilder("Cart Summary:\n");
            for (CartItem item : cartItems) {
                if (item.quantity > 0) {
                    summary.append(item.productName)
                            .append(" x")
                            .append(item.quantity)
                            .append(" = ₱")
                            .append(String.format("%.2f", item.total))
                            .append("\n");
                }
            }
            summary.append("Subtotal: ₱").append(String.format("%.2f", subtotal));
            Toast.makeText(this, summary.toString(), Toast.LENGTH_LONG).show();
        }
    }

    // Get total quantity of items cart
    private int getTotalQuantity() {
        int total = 0;
        for (CartItem item : cartItems) {
            total += item.quantity;
        }
        return total;
    }
}
