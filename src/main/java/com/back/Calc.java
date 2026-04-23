package com.back;

public class Calc {
    public static int run(String text) {
        String[] tokens = text.trim().split("\\s+");

        int current = Integer.parseInt(tokens[0]);

        return run(tokens, 1, current);
    }

    private static int run(String[] tokens, int index, int current) {

        if (index >= tokens.length) {
            return current;
        }

        char oper = tokens[index].charAt(0);
        int right = Integer.parseInt(tokens[index + 1]);

        int next = calculate(current, oper, right);

        return run(tokens, index + 2, next);
    }

    public static int calculate(int left, char oper, int right) {
        int sum = 0;
        switch (oper) {
            case '+':
                sum = left + right;
                return sum;
            case '-':
                sum = left - right;
                return sum;
            case '*':
                sum = left * right;
                return sum;
            default:
                throw new IllegalArgumentException("지원하지 않는 연산자");
        }
    }
}
