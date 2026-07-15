package com.example.project.utils;

import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import com.example.project.CartManager;
import com.example.project.Login;
import com.google.firebase.auth.FirebaseAuth;

public final class AuthNavigator {

    private AuthNavigator() {
    }

    public static void logout(AppCompatActivity activity) {
        FirebaseAuth.getInstance().signOut();
        CartManager.getCartInstance().clearCart();

        Intent intent = new Intent(activity, Login.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        activity.startActivity(intent);
        activity.finish();
    }
}
