package com.ohgiraffers.level01.basic;

public class Calculator {

    /** 함수 호출, 확인용 메소드 */
    public void checkMethod(){
        System.out.println("메소드 호출 확인");
    }

    /** 두 수 입력 받아 합 리턴 */
    public int sumTwoNumber(int a, int b){
        return a + b;
    }

    /** 두 수 입력 받아 차 리턴 */
    public int minusTwoNumber(int a, int b){
        return a - b;
    }

    /** 두 수 입력 받아 곱한 값 리턴 */
    public int multiTwoNumber(int a, int b){
        return a * b;
    }

    /** 두 수 입력 받아 나눈 값 리턴 */
    public int divideTwoNumber(int a, int b){
        return a / b;
    }
}
