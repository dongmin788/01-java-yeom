package ch08;

// 첫달에 1월을 받고 매달 두배씩 받을 때
// 3년째 되는 달에는 얼마를 받는가?

public class ForSalaryTest {
    public static void main(String[] args){

        long salary = 1; // 월급, int의 한게인 약 21억을 넘어서기 때문에 long으로 선언

        for(int mouth = 1; mouth < 36; mouth++){
            System.out.println(mouth + "개월차 급여 : " + salary);
            salary *= 2;
        }
        System.out.println("3년째의 급여 : " + salary);
    }
}
