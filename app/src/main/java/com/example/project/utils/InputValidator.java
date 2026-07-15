package com.example.project.utils;

import java.util.Calendar;
import java.util.regex.Pattern;

public class InputValidator {

    private static final String TEXT_ALLOWED_CHARACTERS = "[A-Za-z0-9 ]+";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$",
            Pattern.CASE_INSENSITIVE
    );

    private InputValidator() {
    }

    public static boolean isInvalidEmail(String email) {
        if (email == null) return true;
        return !EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isInvalidPassword(String password) {
        if (password == null) return true;
        return password.length() < 6 || password.contains("'") || password.contains(" ");
    }

    public static boolean isInvalidFirstName(String firstName) {
        return firstName == null || !firstName.matches(TEXT_ALLOWED_CHARACTERS) || firstName.trim().length() == 0;
    }

    public static boolean isInvalidLastName(String lastName) {
        return lastName == null || !lastName.matches(TEXT_ALLOWED_CHARACTERS) || lastName.trim().length() == 0;
    }

    public static boolean isInvalidStreet(String street) {
        return street == null || !street.matches("[A-Za-z0-9 ]+") || street.trim().length() == 0;
    }

    public static boolean isInvalidCity(String city) {
        return city == null || !city.matches(TEXT_ALLOWED_CHARACTERS) || city.trim().length() == 0;
    }

    public static boolean isInvalidPostalCode(String postalCode) {
        return postalCode == null || !postalCode.matches("^[A-Za-z]\\d[A-Za-z] ?\\d[A-Za-z]\\d$");
    }

    public static boolean isInvalidNumber(String number) {
        return number == null || !number.matches("^\\d{3}[- ]?\\d{3}[- ]?\\d{4}$");
    }

    public static boolean isInvalidCardNumber(String cardNumber) {
        return cardNumber == null || !cardNumber.matches("\\d{12,19}");
    }

    public static boolean isInvalidExpiry(String expiry) {
        if (expiry == null || !expiry.matches("^(0[1-9]|1[0-2])/\\d{2}$")) {
            return true;
        }

        String[] parts = expiry.split("/");
        int month = Integer.parseInt(parts[0]);
        int year = Integer.parseInt("20" + parts[1]);

        Calendar now = Calendar.getInstance();
        int nowMonth = now.get(Calendar.MONTH) + 1;
        int nowYear = now.get(Calendar.YEAR);

        if (year < nowYear) return true;
        return year == nowYear && month < nowMonth;
    }


    public static boolean isInvalidCvv(String cvv) {
        return cvv == null || !cvv.matches("\\d{3,4}");
    }

    public static boolean isInvalidNameOnCard(String nameOnCard) {
        return nameOnCard == null || !nameOnCard.matches(TEXT_ALLOWED_CHARACTERS) || nameOnCard.trim().length() == 0;
    }
}
