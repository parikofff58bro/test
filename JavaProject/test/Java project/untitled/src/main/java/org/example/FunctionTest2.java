package org.example;

public class FunctionTest2 {

    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5,6};
        Summa(arr1);

        int[] arr2 = {1,2,3,4,5,6,7,8,9};
        Summa(arr2);
    }

    public static void Summa(int[] arr) {
        int sum = 0;
        for (int a :  arr)
            sum += a;

        System.out.println(sum);

    }
}
