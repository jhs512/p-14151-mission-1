package com.back;

public class Calc {
    public static int run(String expression) {
        if (expression.contains("*") || expression.contains("/")) {
            expression = expression.replaceAll(" ", "");
            String[] tokens = expression.split("(?=[*/])|(?<=[*/])");

            int result = Integer.parseInt(tokens[0]);
            for (int i = 1; i < tokens.length; i += 2) {
                String operator = tokens[i];
                int operand = Integer.parseInt(tokens[i + 1]);
                if (operator.equals("*")) result *= operand;
                else if (operator.equals("/")) result /= operand;

            }
            return result;
        }

        else {
            expression = expression.replaceAll(" ", "");
            expression = expression.replace("-", "+ -");
            String[] tokens = expression.split("\\+");

            int result = 0;
            for (String token : tokens) {
                if (token.isEmpty()) continue;
                result += Integer.parseInt(token.trim());
            }
            return result;
        }
    }
}
