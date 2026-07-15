package com.example.project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.example.project.utils.AuthNavigator;
import com.google.android.material.navigation.NavigationView;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;

import java.util.ArrayList;
import java.util.List;

public class ProductDetails extends AppCompatActivity {
    TextView product_title, product_description, product_price, product_quantity, quantity_text_cart;
    ViewPager2 product_image;
    ImageView shopping_cart, menu_icon;
    DrawerLayout drawer_layout;
    NavigationView nav_view;
    WormDotsIndicator dotsIndicator;

    Button add_cart, less_button, more_button, go_to_cart;
    int integer_quantity = 1;

    @Override
    protected void onResume() {
        super.onResume();
        updateCartQuantity();
    }

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_details);

        product_title = findViewById(R.id.product_title);
        product_description = findViewById(R.id.product_description);
        product_price = findViewById(R.id.product_price);
        add_cart = findViewById(R.id.add_cart);
        product_quantity = findViewById(R.id.product_quantity);
        less_button = findViewById(R.id.less_button);
        more_button = findViewById(R.id.more_button);
        shopping_cart = findViewById(R.id.shopping_cart);
        menu_icon = findViewById(R.id.menu_icon);
        drawer_layout = findViewById(R.id.drawer_layout);
        nav_view = findViewById(R.id.nav_view);
        product_image = findViewById(R.id.product_image);
        dotsIndicator = findViewById(R.id.image_indicator);
        go_to_cart = findViewById(R.id.go_to_cart);
        shopping_cart = findViewById(R.id.shopping_cart);
        quantity_text_cart = findViewById(R.id.quantity_text_cart);
        updateCartQuantity();

        String id = getIntent().getStringExtra("ID");
        String name = getIntent().getStringExtra("NAME");
        String short_description = getIntent().getStringExtra("SHORT_DESCRIPTION");
        String long_description = getIntent().getStringExtra("LONG_DESCRIPTION");
        Double price = getIntent().getDoubleExtra("PRICE", 0.0);
        List<String> images = getIntent().getStringArrayListExtra("IMAGES");
        if (images == null) {
            images = new ArrayList<>();
        }
        final List<String> productImages = images;

        ImagesPagerAdapter adapter = new ImagesPagerAdapter(productImages);
        product_image.setAdapter(adapter);
        dotsIndicator.attachTo(product_image);

        product_title.setText(name);
        product_description.setText(long_description);
        product_price.setText("$" + price + " CAD");
        product_quantity.setText(String.valueOf(integer_quantity));

        less_button.setOnClickListener(v -> {
            if (integer_quantity > 1) {
                integer_quantity--;
                product_quantity.setText(String.valueOf(integer_quantity));
            }
        });

        more_button.setOnClickListener(v -> {
            integer_quantity++;
            product_quantity.setText(String.valueOf(integer_quantity));
        });

        add_cart.setOnClickListener(v -> {
            Product product = new Product(id, name, price, short_description, long_description, productImages);
            CartManager.getCartInstance().addItemCart(product, integer_quantity);
            updateCartQuantity();
            Toast.makeText(this, "Item successfully added to the cart", Toast.LENGTH_SHORT).show();
        });

        go_to_cart.setOnClickListener(v -> {
            Product product = new Product(id, name, price, short_description, long_description, productImages);
            CartManager.getCartInstance().addItemCart(product, 1);
            updateCartQuantity();
            Toast.makeText(this, "Item successfully added to the cart", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(this, Cart.class);
            startActivity(i);
        });

        shopping_cart.setOnClickListener(v -> {
            Intent i = new Intent(this, Cart.class);
            startActivity(i);
        });

        menu_icon.setOnClickListener(v -> drawer_layout.openDrawer(GravityCompat.START));

        nav_view.setNavigationItemSelectedListener(item -> {
            int idMenu = item.getItemId();

            if (idMenu == R.id.nav_products) {
                Intent i = new Intent(this, ProductGrid.class);
                startActivity(i);
            }
            if (idMenu == R.id.nav_cart) {
                Intent i = new Intent(this, Cart.class);
                startActivity(i);
            }
            if (idMenu == R.id.nav_checkout) {
                Intent i = new Intent(this, Checkout.class);
                startActivity(i);
            }
            if (idMenu == R.id.nav_logout) {
                AuthNavigator.logout(this);
                return true;
            }
            drawer_layout.closeDrawer(GravityCompat.START);
            return true;
        });


    }

    private void updateCartQuantity() {
        int count = CartManager.getCartInstance().getTotalProducts();
        quantity_text_cart.setText(String.valueOf(count));
    }
}
