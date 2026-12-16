package org.example;

public class FunctionTest {
    public static void main(String[] args) {
        //infoTest("Hello");
       // infoTest("Man");
        //String newWord = "Wow";
        //infoTest(newWord);
       int result =  Summary(34,45);
        infoTest(String.valueOf(result));
    }

    public static int Summary(int a, int b) {

        int sum = a + b;

       // infoTest(String.valueOf(sum) );
        return sum;
    }
    public static void infoTest(String word) {
        System.out.print(word);
        System.out.println("!");
    }
}
