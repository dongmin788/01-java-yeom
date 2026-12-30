package ch08;

public class ForSolve {
    public static void main(String[] args){
        int sum = 0;
        // 1~100 합계

        for(int i = 1; i <= 100; i++){
            sum += i;
        }
        System.out.println("1~100의 합계 : " + sum);
        // 1~100 홀수 합계
        int oddSum = 0;

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 1) {
                oddSum += i;
            }
        }
        System.out.println("1~100 홀수 합계 : " + oddSum);
       // 1~100 짝수 합계

        int evenSum = 0;

        for(int i = 1; i <= 100; i++){
            if (i % 2 == 0){
                evenSum += i;
            }
        }
        System.out.println("1~100 짝수 합계 : " + evenSum);
    }
}
