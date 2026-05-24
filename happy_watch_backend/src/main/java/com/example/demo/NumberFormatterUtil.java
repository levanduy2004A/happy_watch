package com.example.demo;

import java.text.DecimalFormat;

public class NumberFormatterUtil {
    public static String formatRevenue(Double revenue) {
        DecimalFormat df = new DecimalFormat("#,###.00");
        return df.format(revenue != null ? revenue : 0.0);
    }
}
