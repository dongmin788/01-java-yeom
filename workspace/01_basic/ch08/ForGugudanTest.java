package ch08;

    // 입력받은 숫자로 구구단을 출력

import java.util.Scanner;

public class ForGugudanTest {
    public static void main(String[] args){

        int dan = Integer.parseInt(args[0]);

        for(int i =1; i <= 9; i++){
            System.out.printf("%d X %d = %d\n", dan, i, dan * i);
        }

    }
}
