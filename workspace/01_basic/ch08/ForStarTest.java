package ch08;



public class ForStarTest {
    public static void main(String[] args){

        star1();
        System.out.println();
        star2();
        System.out.println();
        star3();
        System.out.println();
        star4();
        System.out.println();
        star5();
    }

    // *****
    // *****
    // *****
    // *****
    // *****
    static void star1(){
        for(int i = 0; i < 5; i ++){
            for(int j = 0; j < 5; j ++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    // *
    // **
    // ***
    // ****
    // *****
    static void star2(){
        for(int i = 0; i < 1 ; i++){
            System.out.print("*");
        }
        System.out.println();

        for(int i = 0; i < 2 ; i++){
            System.out.print("*");
        }
        System.out.println();

        for(int i = 0; i < 3 ; i++){
            System.out.print("*");
        }
        System.out.println();

        for(int i = 0; i < 4 ; i++){
            System.out.print("*");
        }
        System.out.println();

        for(int i = 0; i < 5 ; i++){
            System.out.print("*");
        }
        System.out.println();
    }
    // *
    // **
    // ***
    // ****
    // *****
    static void star3(){

        for(int i = 0; i < 5; i++){ // i : 0 1 2 3 4
            for(int j = 0; j < i + 1 ; j++){ // 1 2 3 4 5
                System.out.print("*");
            }
            System.out.println();
        }

    }
    //*****
    //****
    //***
    //**
    //*
    static void star4(){
        for(int i = 0; i < 5; i++){ // i : 0 1 2 3 4
            for(int j = 0; j < 5 - i ; j++){ // 5 4 3 2 1
                System.out.print("*");
            }
            System.out.println();
        }
    }
    //    *
    //   **
    //  ***
    // ****
    //*****
    static void star5(){
        for(int i = 0; i < 5; i++){ // i : 0 1 2 3 4
            for(int j = 0; j < 4 - i  ; j++){ // 스페이스  4 3 2 1 0
                System.out.print(" ");
            }
            for(int j = 0; j < i + 1 ; j++){ // * : 1 2 3 4 5
                System.out.print("*");
            }
            System.out.println();
        }

    }

}
