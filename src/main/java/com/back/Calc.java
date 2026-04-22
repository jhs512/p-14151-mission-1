package com.back;

import java.util.Arrays;

public class Calc {
    static final String ADD = "+";
    static final String SUB = "-";

    public static int run(String s) {
        String[] items = s.split(" ");
        int lop = Integer.parseInt(items[0]);
        int rop = Integer.parseInt(items[2]);
        switch(items[1]) {
            case ADD: return lop + rop;
            case SUB: return lop - rop;
            default: return -1;
        }
    }
}
