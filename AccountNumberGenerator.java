package com.smartbank.util;

public class AccountNumberGenerator {
    private static int counter = 1000;

    public static synchronized String generateAccountNumber() {
        return "SB" + (++counter);
    }
}
