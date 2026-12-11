package com.automation.utils;

public final class PriceUtil {

    private PriceUtil() {}

    public static double parse(String text) {
        String onlyNumber = text.replaceAll("[^0-9.]", "");
        return Double.parseDouble(onlyNumber);
    }
}
