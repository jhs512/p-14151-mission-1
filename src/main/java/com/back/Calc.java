package com.back;

import java.util.Arrays;

public class Calc {

    public static int run(String s) {
        int[] operands = Arrays.stream(s.split(" \\+ ")).mapToInt(Integer::parseInt).toArray();
        return operands[0]+operands[1];
    }
}
