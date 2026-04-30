package com.back;

public class Calc {
    public static int run(String expr) {
        String[] parts = expr.split(" ");
        int result = Integer.parseInt(parts[0]);

        for (int i = 1; i < parts.length; i += 2) {
            String op = parts[i];
            int value = Integer.parseInt(parts[i + 1]);

            if ("+".equals(op)) result += value;
            else if ("-".equals(op)) result -= value;
            else if ("*".equals(op)) result *= value;
        }

        return result;
    }
}
