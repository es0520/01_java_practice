package com.ohgiraffers.level02.normal;

import java.util.Random;

// Random 한 번만 쓸 순 없는지
public class RandomMaker {

    /** 1 ~ 100 사이의 정수 난수 반환 메소드*/
    public int generate(){
        Random random = new Random();
        return random.nextInt(100) + 1;
    }

    /** min ~ max 사이의 정수 난수 반환 메소드 */
    public int generateInRange(int min, int max){
        Random random = new Random();
        return random.nextInt(max) + min;
    }
}
