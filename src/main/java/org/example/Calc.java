package org.example;



//다항식 계산기 구현
//Stack 자료구조 사용금지, 재귀함수로 풀어주세요.
//GPT 사용금지
//t1 부터 순서대로 클리어 해주세요.
//build.gradle.kts의 dependencies 블록에 testImplementation("org.assertj:assertj-core:3.27.6") 추가하여 assertThat 사용
//TDD의 3단계 싸이클 : red, green, blue
//
//red == 실패 : 실패하는 테스트를 작성
//목표를 설정하는 단계
//green == 성공 : 최대한 꼼수를 써서 테스트를 통과시킴
//어떠한 방법으로더 더 이상 꼼수를 쓸 수 없거나 구현을 쉽게할 수 있는 상태라면 구현
//blue == 리팩토링 : 리팩토링(목표를 달성하는 단계)
//리팩토링을 하면서 자연스럽게 구현을 할 수 있으면 구현을 해도 됨
//성공하는 테스트케이스를 더 추가해도 됩니다.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Calc {
    public static int run(String mathEx)
    {
      int answer = 0;
      List<String> str = new ArrayList<>(Arrays.asList(mathEx.split(" ")));
      answer = Integer.parseInt(parsingProc(str, 1,str.getFirst()));
      return answer;
    }

    private static String parsingProc(List<String> mathEx, int idx, String num)
    {
        if(mathEx.size() <= idx)return num;
        String cur = mathEx.get(idx);
        String answer = num;
        switch(cur)
        {
            case "+":
                answer = plus(num, mathEx.get(idx+1));
                break;
            case "-":
                answer = minus(num, mathEx.get(idx+1));
                break;
            case "*":
                answer = multi(num, mathEx.get(idx+1));
                break;
        }
        return parsingProc(mathEx,idx+1, answer);
    }


    private static  String plus(String num1, String num2)
    {
        int num3 = Integer.parseInt(num1) + Integer.parseInt(num2);
        String answer = String.valueOf(num3);
        return answer;
    }
    private static String minus(String num1, String num2)
    {
        int num3 = Integer.parseInt(num1) - Integer.parseInt(num2);
        String answer = String.valueOf(num3);
        return answer;
    }
    private static String multi(String num1, String num2)
    {
        int num3 = Integer.parseInt(num1) * Integer.parseInt(num2);
        String answer = String.valueOf(num3);
        return answer;
    }
}
