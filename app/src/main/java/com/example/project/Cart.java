package com.example.project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.project.utils.AuthNavigator;
import com.google.android.material.navigation.NavigationView;

import java.util.Locale;

public class Cart extends AppCompatActivity {

    RecyclerView cart_recycler;
    CartAdapter cart_adapter;
    ImageView menu_icon;
    TextView total_value, total_value_no_taxes;
    Button checkout_button;
    DrawerLayout drawer_layout;
    NavigationView nav_view;

    @SuppressLint("DefaultLocale")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);
        cart_recycler = findViewById(R.id.cart_recycler);
        total_value = findViewById(R.id.total_value);
        checkout_button = findViewById(R.id.checkout_button);
        total_value_no_taxes = findViewById(R.id.total_value_no_taxes);
        menu_icon = findViewById(R.id.menu_icon);
        drawer_layout = findViewById(R.id.drawer_layout);
        nav_view = findViewById(R.id.nav_view);


        cart_recycler.setLayoutManager(new LinearLayoutManager(this));

        cart_adapter = new CartAdapter(CartManager.getCartInstance().getCartList(), total -> {
            total_value_no_taxes.setText(String.format(Locale.CANADA, "$%.3f CAD", total));
            total_value.setText(String.format(Locale.CANADA, "$%.3f CAD", total + total * 0.13));
        });

        cart_recycler.setAdapter(cart_adapter);

        checkout_button.setOnClickListener(v -> {
            Intent i = new Intent(this, Checkout.class);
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
                drawer_layout.closeDrawer(GravityCompat.START);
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
    }
}
