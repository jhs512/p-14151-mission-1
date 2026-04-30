package com.back;

public class Calc {
    public static int run(String exp){
        String[] expBits = exp.split(" ");
        int result = Integer.parseInt(expBits[0]);

        for(int i = 1; i < expBits.length; i+=2){
            String op = expBits[i];
            int number = Integer.parseInt(expBits[i+1]);

            if(op.equals("+")){
                result += number;
            }else if(op.equals("-")){
                result -= number;
            }else if(op.equals("*")){
                result *= number;
            }
        }

        return result;
    }
}