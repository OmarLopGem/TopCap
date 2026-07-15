package com.example.project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.example.project.utils.AuthNavigator;
import com.example.project.utils.InputValidator;
import com.google.android.material.navigation.NavigationView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import java.util.Locale;


public class Checkout extends AppCompatActivity {
    EditText user_first_name, user_last_name, user_street, user_city, user_postal_code, user_number, card_number, card_expiry, card_cvv, name_on_card;
    RadioGroup payment_checkbox;
    Button pay_button, cancel_button;
    RadioButton credit_card, debit_card, portal;
    Spinner user_province;
    ImageView menu_icon, shopping_cart;
    Boolean isValid;
    TextView checkout_total, quantity_text_cart;
    DrawerLayout drawer_layout;
    NavigationView nav_view;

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
        setContentView(R.layout.activity_checkout);

        user_first_name = findViewById(R.id.user_first_name);
        user_last_name = findViewById(R.id.user_last_name);
        user_street = findViewById(R.id.user_street);
        user_city = findViewById(R.id.user_city);
        user_province = findViewById(R.id.user_province);
        user_postal_code = findViewById(R.id.user_postal_code);
        user_number = findViewById(R.id.user_number);
        card_number = findViewById(R.id.card_number);
        card_expiry = findViewById(R.id.card_expiry);
        card_cvv = findViewById(R.id.card_cvv);
        payment_checkbox = findViewById(R.id.payment_checkbox);
        credit_card = findViewById(R.id.credit_card);
        debit_card = findViewById(R.id.debit_card);
        portal = findViewById(R.id.portal);
        pay_button = findViewById(R.id.pay_button);
        cancel_button = findViewById(R.id.cancel_button);
        checkout_total = findViewById(R.id.checkout_total);
        name_on_card = findViewById(R.id.name_card);
        menu_icon = findViewById(R.id.menu_icon);
        drawer_layout = findViewById(R.id.drawer_layout);
        shopping_cart = findViewById(R.id.shopping_cart);
        nav_view = findViewById(R.id.nav_view);
        quantity_text_cart = findViewById(R.id.quantity_text_cart);
        updateCartQuantity();

        String[] provinces = {"Province", "AB", "BC", "MB", "NB", "NL", "NS", "ON", "PE", "QC", "SK"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, provinces);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        user_province.setAdapter(adapter);
        updatePaymentFieldsState(false);

        double total = CartManager.getCartInstance().getCartTotal();
        double total_final = total + (total * 0.13);

        checkout_total.setText(String.format(Locale.CANADA, "TOTAL: $%.2f CAD", total_final));

        payment_checkbox.setOnCheckedChangeListener((group, checkedId) -> {
            boolean requiresCardDetails = checkedId == R.id.credit_card || checkedId == R.id.debit_card;
            updatePaymentFieldsState(requiresCardDetails);
            if (checkedId != -1) {
                credit_card.setError(null);
                debit_card.setError(null);
                portal.setError(null);
            }
        });

        card_expiry.addTextChangedListener(new android.text.TextWatcher() {

            private String current = "";
            @Override
            public void afterTextChanged(Editable s) {
                if (!s.toString().equals(current)) {
                    String clean = s.toString().replaceAll("\\D", "");

                    if (clean.length() > 4) clean = clean.substring(0,4);

                    String formatted = "";

                    if (clean.length() >= 2) {
                        formatted = clean.substring(0,2) + "/" + clean.substring(2);
                    } else {
                        formatted = clean;
                    }

                    current = formatted;
                    card_expiry.removeTextChangedListener(this);
                    card_expiry.setText(formatted);
                    card_expiry.setSelection(formatted.length());
                    card_expiry.addTextChangedListener(this);
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
        });


        pay_button.setOnClickListener(v -> {
            isValid = true;
            int selectedPaymentId = payment_checkbox.getCheckedRadioButtonId();
            boolean requiresCardDetails = selectedPaymentId == R.id.credit_card || selectedPaymentId == R.id.debit_card;

            if (InputValidator.isInvalidFirstName(user_first_name.getText().toString())) {
                user_first_name.setError("Name is required and must be valid");
                isValid = false;
            }

            if (InputValidator.isInvalidLastName(user_last_name.getText().toString())) {
                user_last_name.setError("Last name is required and must be valid");
                isValid = false;
            }

            if (InputValidator.isInvalidStreet(user_street.getText().toString())) {
                user_street.setError("Street is required and must be valid");
                isValid = false;
            }

            if (InputValidator.isInvalidCity(user_city.getText().toString())) {
                user_city.setError("City is required and must be valid");
                isValid = false;
            }

            String province = user_province.getSelectedItem().toString();

            if (province.equals("Province")) {
                TextView errorText = (TextView) user_province.getSelectedView();
                if (errorText != null) {
                    errorText.setError("");
                    errorText.setText("Please select a province");
                }
                isValid = false;
            }

            if (InputValidator.isInvalidPostalCode(user_postal_code.getText().toString())) {
                user_postal_code.setError("Postal Code is required and must be valid");
                isValid = false;
            }

            if (InputValidator.isInvalidNumber(user_number.getText().toString())) {
                user_number.setError("Phone Number is required and must be valid");
                isValid = false;
            }

            if (selectedPaymentId == -1) {
                credit_card.setError("Select a payment option");
                debit_card.setError("Select a payment option");
                portal.setError("Select a payment option");
                isValid = false;
            }

            if (requiresCardDetails) {
                if (InputValidator.isInvalidCardNumber(card_number.getText().toString())) {
                    card_number.setError("Card number is required and must be valid");
                    isValid = false;
                }

                if (InputValidator.isInvalidExpiry(card_expiry.getText().toString())) {
                    card_expiry.setError("Expiry date is required and must be valid");
                    isValid = false;
                }

                if (InputValidator.isInvalidCvv(card_cvv.getText().toString())) {
                    card_cvv.setError("CVV is required and must be valid");
                    isValid = false;
                }

                if (InputValidator.isInvalidNameOnCard(name_on_card.getText().toString())) {
                    name_on_card.setError("Name on CCard is required and must be valid");
                    isValid = false;
                }
            } else {
                card_number.setError(null);
                card_expiry.setError(null);
                card_cvv.setError(null);
                name_on_card.setError(null);
            }

            if (isValid) {
                Toast.makeText(this, "Your payment was successful", Toast.LENGTH_SHORT).show();
                Intent i = new Intent(this, ThankYou.class);
                startActivity(i);

            } else {
                Toast.makeText(this, "Payment failed, please check your information", Toast.LENGTH_SHORT).show();
            }

        });

        cancel_button.setOnClickListener(v -> finish());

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

                drawer_layout.closeDrawer(GravityCompat.START);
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

    private void updatePaymentFieldsState(boolean enabled) {
        card_number.setEnabled(enabled);
        card_expiry.setEnabled(enabled);
        card_cvv.setEnabled(enabled);
        name_on_card.setEnabled(enabled);

        if (!enabled) {
            card_number.getText().clear();
            card_expiry.getText().clear();
            card_cvv.getText().clear();
            name_on_card.getText().clear();
            card_number.setError(null);
            card_expiry.setError(null);
            card_cvv.setError(null);
            name_on_card.setError(null);
        }
    }
}
