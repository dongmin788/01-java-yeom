package ch08;

// 구구단 2~9단 출력
// 2x1 = 2, 3x1 = 3, 4x1 = 4 ...
// 2X2 = 4, 3x2 = 6, 4x2 = 8 ...
// 2x3 = 6, 3x3 = 9, 4x3 = 12 ...
// ...
// 2x9 = 18, 3x9 = 27, 4x9 = 36 ...
public class ForGugudanAllTest {
    public static void main(String[] args){

        for(int i = 1; i <= 9; i++){ // 1~9 행
            for(int j = 2; j <= 9; j++){ // 2~9 단
                System.out.printf("%d X %d = %d\t",j, i, i*j);
            }
            System.out.println();
        }

    }
}
