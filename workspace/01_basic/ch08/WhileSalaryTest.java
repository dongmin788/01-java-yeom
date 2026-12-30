package ch08;

    // 첫달에 1월을 받고 매달 두배씩 받을 때
    // 몇달이 지나야 급여가 1억을 넘기는가?

public class WhileSalaryTest {
    public static void main(String[] args){

        int mouth = 1; //근무 개월
        int salary =1; // 월급

        while (salary < 100000000){
            salary *= 2;
            mouth++;
        }

        System.out.println(mouth + "달의 월급 : " + salary);
    }
}
