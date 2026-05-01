package org.csh;

import java.util.Arrays;

public class Calc {
    public static int run(String input) {
        int result = 0;
        boolean flag = true;
        String[] splitBits = input.split(" ");
        for(int i=0; i<splitBits.length; i++) {
            String bits = splitBits[i].trim();
            if(bits.equals("+")) {
                if(flag) {
                    result = Integer.parseInt(splitBits[i-1].trim()) + Integer.parseInt(splitBits[i+1].trim());
                    flag = false;
                } else {
                    result += Integer.parseInt(splitBits[i+1].trim());
                }
            } else if(bits.equals("-")) {
                if(flag) {
                    result = Integer.parseInt(splitBits[i-1].trim()) - Integer.parseInt(splitBits[i+1].trim());
                    flag = false;
                } else {
                    result -= Integer.parseInt(splitBits[i+1].trim());
                }
            } else if(bits.equals("*")) {
                if(flag) {
                    result = Integer.parseInt(splitBits[i-1].trim()) * Integer.parseInt(splitBits[i+1].trim());
                    flag = false;
                } else {
                    result *= Integer.parseInt(splitBits[i+1].trim());
                }
            } else if(bits.equals("/")) {
                if(flag) {
                    result = Integer.parseInt(splitBits[i-1].trim()) / Integer.parseInt(splitBits[i+1].trim());
                    flag = false;
                } else {
                    result /= Integer.parseInt(splitBits[i+1].trim());
                }
            }
        }
        return result;
    }
}
