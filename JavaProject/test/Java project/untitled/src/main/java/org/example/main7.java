package org.example;

import org.example.db.db;

 class main7 {

    public main7(){}

    public static void main(String[] args) {
        db db = new db();
        final int num = 15;

        Person object1 = new Person();
       Person object2 = new Person();
        Person object3 = new Person();
        Person.GetCount();


       add(5,7);
        add(5,7,4);
        add(5.6f,7.1f);
        add("Hello","Roma");


    }

    public static void add(int a, int b) {
        int res = a+b;
        System.out.println("Result:" + res);
    }

     public static void add(int a, int b, int c) {
         int res = a+b+c;
         System.out.println("Result:" + res);
     }

     public static void add(float a, float b) {
         float res = a+b;
         System.out.println("Result:" + res);
     }
     public static void add(String a, String b) {
         String res = a+b;
         System.out.println("Result:" + res);
     }
}
