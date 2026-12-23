package com.ohgiraffers.level03.hard;

public class Application03 {
    public static void main(String[] args) {
        /* Q3. 자동 형변환과 명시적 형변환의 차이를 직접 확인하는 문제입니다.
         *  다음 두 변수를 선언하고, 아래 조건에 맞춰 결과를 출력하세요.
         *
         *   - int iNum = 10;
         *   - double dNum = 3.5;
         *
         *  ① 두 값을 더한 결과(자동 형변환)
         *  ② 위 ①의 결과를 int 로 강제 형변환한 결과(명시적 형변환)
         *  ③ char 'A' 와 int 1 을 더한 결과(자동 형변환)
         *  ④ 위 ③의 결과를 char 로 강제 형변환한 결과(명시적 형변환)
         *
         * -- 출력 예시 --
         * iNum + dNum (자동) : 13.5
         * (int)(iNum + dNum) (강제) : 13
         * 'A' + 1 (자동) : 66
         * (char)('A' + 1) (강제) : B
         * */

        int iNum = 10;
        double dNum = 3.5;

        System.out.println("iNum + dNum (자동) : " + (iNum + dNum));
        System.out.println("(int)(iNum + dNum) (강제) " + (int)(iNum + dNum));
        System.out.println("'A' + 1 (자동) : " + ('A' + 1));
        System.out.println("(char)('A' + 1) (강제) : " + (char)('A' + 1));
    }
}
