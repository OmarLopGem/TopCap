package com.example.project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.project.utils.AuthNavigator;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ProductGrid extends AppCompatActivity {

    RecyclerView recyclerView;
    RecyclerView.Adapter mAdapter;
    RecyclerView.LayoutManager layoutManager;
    List<Product> productList = new ArrayList<>();
    ImageView shopping_cart, menu_icon;
    DatabaseReference productReference;
    DrawerLayout drawer_layout;
    TextView quantity_text_cart;
    NavigationView nav_view;

    @Override
    protected void onResume() {
        super.onResume();
        updateCartQuantity();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_grid);

        recyclerView = findViewById(R.id.rView);
        shopping_cart = findViewById(R.id.shopping_cart);
        layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        mAdapter = new ProductAdapter(productList, this::updateCartQuantity);
        recyclerView.setAdapter(mAdapter);
        menu_icon = findViewById(R.id.menu_icon);
        drawer_layout = findViewById(R.id.drawer_layout);
        nav_view = findViewById(R.id.nav_view);
        quantity_text_cart = findViewById(R.id.quantity_text_cart);
        updateCartQuantity();

        productReference = FirebaseDatabase.getInstance().getReference().child("products");

        productReference.addValueEventListener(new ValueEventListener() {
            @SuppressLint("NotifyDataSetChanged")
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                productList.clear();
                for (DataSnapshot item : snapshot.getChildren()) {
                    Product product = item.getValue(Product.class);
                    if (product != null) {
                        if (product.getId() == null) {
                            product.setId(item.getKey());
                        }
                        productList.add(product);
                    }
                }
                ((ProductAdapter)mAdapter).resetQuantities(productList.size());

                mAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ProductGrid.this, "There was an error", Toast.LENGTH_SHORT).show();
            }
        });



        menu_icon.setOnClickListener(v -> drawer_layout.openDrawer(GravityCompat.START));

        nav_view.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_products) {
                drawer_layout.closeDrawer(GravityCompat.START);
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
