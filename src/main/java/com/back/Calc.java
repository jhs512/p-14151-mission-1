package com.back;

public class Calc {
    public static int run(String expression) {

        String[] a = expression.split(" ");

        int result = 0;

        for (int i = 0; i < a.length-2; i+=2) {
            if(a[i+1].equals("+")){
                result = Integer.parseInt(a[i]) + Integer.parseInt(a[i+2]);
                a[i+2] = result+"";
            }else if(a[i+1].equals("-")){
                result = Integer.parseInt(a[i]) - Integer.parseInt(a[i+2]);
                a[i+2] = result+"";
            } else if(a[i+1].equals("*")){
                result = Integer.parseInt(a[i]) * Integer.parseInt(a[i+2]);
                a[i+2] = result+"";
            }
        }

        return result;
    }
}
