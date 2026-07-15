# TopCap

[Read this README in Spanish](README.es.md)

TopCap is a native Android e-commerce application built in Java with Firebase. The project simulates the core shopping flow of a cap store, including authentication, product browsing, product details, cart management, checkout validation, and purchase confirmation.

This repository is intended as a portfolio project that showcases Android fundamentals, Firebase integration, UI navigation across multiple activities, and client-side validation for a complete mobile shopping experience.

## Overview

Users can:

- Register and sign in with Firebase Authentication
- Browse products loaded from Firebase Realtime Database
- Open a product details screen with an image carousel
- Add items to a local cart
- Update quantities and review totals
- Complete a validated checkout flow
- Finish a purchase and clear the cart

## Tech Stack

- Java
- Android SDK
- AndroidX
- Material Components
- Firebase Authentication
- Firebase Realtime Database
- Firebase Storage
- Glide
- ViewPager2
- Dots Indicator

## Main Features

- Multi-screen Android flow using Activities
- Firebase-backed authentication and registration
- Realtime product catalog loading
- Product image slider on the details screen
- In-memory cart management with quantity controls
- Checkout form validation for shipping and payment data
- Portrait and landscape XML layouts

## Project Structure

```text
app/src/main/java/com/example/project
|- Main.java              # Landing screen
|- Login.java             # Register and sign-in flow
|- ProductGrid.java       # Product listing screen
|- ProductDetails.java    # Product detail screen
|- Cart.java              # Cart summary screen
|- Checkout.java          # Checkout and payment form
|- ThankYou.java          # Final confirmation screen
|- ProductAdapter.java    # Product list adapter
|- CartAdapter.java       # Cart list adapter
|- ImagesPagerAdapter.java
|- CartManager.java       # In-memory cart state
|- Product.java
|- CartItem.java
|- User.java
`- utils/
   |- AuthNavigator.java
   `- InputValidator.java
```

## Firebase Data Used by the App

The current implementation expects Firebase services and data similar to:

- Authentication
  - Email/password sign-in and registration
- Realtime Database
  - `users/`
  - `products/`

Each product should provide values compatible with the `Product` model:

- `id`
- `productName`
- `productPrice`
- `shortDescription`
- `longDescription`
- `images` as a list of image URLs

## Requirements

- Android Studio
- Android SDK for API 36
- Min SDK 33
- JDK 17 or newer
- A Firebase project configured for Android

## Setup

1. Open the `Project` folder in Android Studio.
2. Make sure Android Studio uses its bundled JDK, or another JDK 17+ installation.
3. Create your own Firebase project.
4. Enable Email/Password authentication in Firebase Authentication.
5. Create a Realtime Database and populate the `products` node.
6. Place your own `google-services.json` file inside `app/`.
7. Sync Gradle and run the app.

## Quality Checks

The project was verified in this workspace with:

```powershell
.\gradlew.bat testDebugUnitTest --no-daemon
.\gradlew.bat lintDebug --no-daemon
```

## Notes Before Publishing

- Do not commit `app/google-services.json`
- Do not commit `local.properties`
- Do not commit generated `build/` artifacts
- Consider renaming the Java package from `com.example.project` to a real reverse-domain package before a final production release
- Add screenshots or a short demo GIF to make the repository stronger as a portfolio piece

## Suggested Future Improvements

- Persist cart data across app restarts
- Store completed orders after checkout
- Add order history
- Improve empty and offline states
- Replace generic package naming with production-ready identifiers
- Expand unit test coverage for validation and cart flows
