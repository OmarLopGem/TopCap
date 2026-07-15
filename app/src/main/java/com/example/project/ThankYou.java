package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.project.utils.AuthNavigator;
import com.google.android.material.navigation.NavigationView;

public class ThankYou extends AppCompatActivity {
    ImageView menu_icon, shopping_cart;
    DrawerLayout drawer_layout;
    NavigationView nav_view;
    Button home_button;
    TextView quantity_text_cart;

    @Override
    protected void onResume() {
        super.onResume();
        updateCartQuantity();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_thank_you);
        home_button = findViewById(R.id.home_button);
        menu_icon = findViewById(R.id.menu_icon);
        drawer_layout = findViewById(R.id.drawer_layout);
        shopping_cart = findViewById(R.id.shopping_cart);
        nav_view = findViewById(R.id.nav_view);
        quantity_text_cart = findViewById(R.id.quantity_text_cart);

        CartManager.getCartInstance().clearCart();

        home_button.setOnClickListener(v -> {
            Intent i = new Intent(this, ProductGrid.class);
            startActivity(i);
        });

        menu_icon.setOnClickListener(v -> drawer_layout.openDrawer(GravityCompat.START));

        nav_view.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_products) {
                Intent i = new Intent(this, ProductGrid.class);
                startActivity(i);
            }
            if (id == R.id.nav_cart) {
                Intent i = new Intent(this, Cart.class);
                startActivity(i);
            }
            if (id == R.id.nav_checkout) {
                Intent i = new Intent(this, Checkout.class);
                startActivity(i);
            }
            if (id == R.id.nav_logout) {
                AuthNavigator.logout(this);
                return true;
            }
            drawer_layout.closeDrawer(GravityCompat.START);
            return true;
        });

        shopping_cart.setOnClickListener(v -> {
            Intent i = new Intent(this, Cart.class);
            startActivity(i);
        });
    }

    private void updateCartQuantity() {
        int count = CartManager.getCartInstance().getTotalProducts();
        quantity_text_cart.setText(String.valueOf(count));
    }
}
