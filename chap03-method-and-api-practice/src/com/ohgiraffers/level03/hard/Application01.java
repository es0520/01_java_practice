package com.ohgiraffers.level03.hard;

import java.util.Scanner;

public class Application01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 정수 : ");
        int first = sc.nextInt();
        System.out.print("두 번째 정수 : ");
        int second = sc.nextInt();
        System.out.print("연산 기호(+, -, *, /) : ");
        char op = sc.next().charAt(0);

        if (op == '/' && second == 0) {
            System.out.println("0으로 나눌 수 없습니다.");
            return;
        }

        int result = switch (op) {
            case '+' -> first + second;
            case '-' -> first - second;
            case '*' -> first * second;
            case '/' -> first / second;

            default -> {
                System.out.println("지원하지 않는 연산입니다.");
                yield 0;
            }
        };

        System.out.printf("%d %c %d = %d",first,op,second,result);
}
}
