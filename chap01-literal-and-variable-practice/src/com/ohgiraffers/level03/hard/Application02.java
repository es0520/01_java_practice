package com.ohgiraffers.level03.hard;

public class Application02 {
    public static void main(String[] args) {
        /* Q2. 다음 변수들을 선언하고, 형변환 시 발생하는 데이터 손실을 직접 확인하세요.
         *  단, 강제 형변환(명시적 형변환) 문법을 사용해야 합니다.
         *
         *   - double dNum = 3.99;
         *   - long lNum = 12345678901L;
         *
         *  dNum 을 int 로 변환했을 때의 결과(소수점 손실)와,
         *  lNum 을 int 로 변환했을 때의 결과(상위 비트 손실)를 출력하세요.
         *
         * -- 출력 예시 --
         * double 원본 : 3.99
         * int 로 강제 변환 : 3
         * long 원본 : 12345678901
         * int 로 강제 변환 : -539222987
         * */

        double dNum = 3.99;
        long lNum = 12345678901L;

        System.out.println("double 원본 : " + dNum);
        System.out.println("int로 강제 변환 : " + (int)dNum);
        System.out.println("long 원본 : " + lNum);
        System.out.println("int로 강제 변환 : " + (int)lNum);
    }
}
