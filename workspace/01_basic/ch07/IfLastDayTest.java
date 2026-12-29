package ch07;

public class IfLastDayTest {
    public static void main(String[] args){

        int mouth = 4;



        //v03
        if(mouth == 2){
            System.out.println(mouth + "월의 마지막 날은 28일 입니다.");
        } else if (mouth == 4 || mouth == 6 || mouth == 9 || mouth == 11) {
            System.out.println(mouth + "월의 마지막 날은 30일 입니다.");
        } else {
            System.out.println(mouth + "월의 마지막 날은 31일 입니다.");
        }







        //v02
        if(mouth == 1 || mouth == 3 || mouth == 5 || mouth == 7 || mouth == 8 || mouth == 10 ||mouth == 12){
            System.out.println(mouth + "월의 마지막 날은 31일 입니다.");
        } else if (mouth == 4 || mouth == 6 || mouth == 9 || mouth == 11) {
            System.out.println(mouth + "월의 마지막 날은 30일 입니다.");
        } else {
            System.out.println(mouth + "월의 마지막 날은 28일 입니다.");
        }


        // v01
        if(mouth == 1){
            System.out.println(mouth + "월의 마지막 날은 31일 입니다.");
        }else if(mouth == 2){
            System.out.println(mouth + "월의 마지막 날은 28일 입니다.");
        } else if(mouth == 3){
            System.out.println(mouth + "월의 마지막 날은 31일 입니다.");
        }else if(mouth == 4){
            System.out.println(mouth + "월의 마지막 날은 30일 입니다.");
        }else if(mouth == 5){
            System.out.println(mouth + "월의 마지막 날은 31일 입니다.");
        }else if(mouth == 6){
            System.out.println(mouth + "월의 마지막 날은 30일 입니다.");
        }else if(mouth == 7){
            System.out.println(mouth + "월의 마지막 날은 31일 입니다.");
        }else if(mouth == 8){
            System.out.println(mouth + "월의 마지막 날은 31일 입니다.");
        }else if(mouth == 9){
            System.out.println(mouth + "월의 마지막 날은 30일 입니다.");
        }else if(mouth == 10){
            System.out.println(mouth + "월의 마지막 날은 31일 입니다.");
        }else if(mouth == 11){
            System.out.println(mouth + "월의 마지막 날은 30일 입니다.");
        }else if(mouth == 12) {
            System.out.println(mouth + "월의 마지막 날은 31일 입니다.");
        }
    }
}
