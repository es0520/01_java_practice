package com.ohgiraffers.level03.hard;

import java.util.Scanner;

public class Application02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 입력
        System.out.print("나이를 입력하세요: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("이름을 입력하세요: ");
        String name = sc.nextLine();
        System.out.print("좋아하는 색을 한 단어로 입력하세요: ");
        String color = sc.next();

        // 출력
        System.out.println("나이: " + age);
        System.out.println("이름: " + name);
        System.out.println("좋아하는 색: " + color);
    }
}
