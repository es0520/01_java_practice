package com.ohgiraffers.level01.basic;

public class Application01 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // 메소드 호출 확인
        calc.checkMethod();

        // 연산 후 값 리턴
        System.out.printf("%d과 %d의 합: %d\n",10, 20, calc.sumTwoNumber(10, 20));
        System.out.printf("%d과 %d의 차: %d\n",10, 5, calc.minusTwoNumber(10, 5));
        System.out.printf("%d과 %d의 곱: %d\n",10, 5, calc.multiTwoNumber(10, 5));
        System.out.printf("%d과 %d의 나눈 후 몫: %d\n",10, 5, calc.divideTwoNumber(10, 5));
    }
}
