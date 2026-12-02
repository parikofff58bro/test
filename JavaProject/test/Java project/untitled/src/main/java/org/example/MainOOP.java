package org.example;

public class MainOOP {

    public static void main(String[] args) {
        Car bmw = new Car(150f,5000,"White",new byte[]{1,10,100,0});

        Truck truck = new Truck(150f,3000,"White",true);
        truck.setloaded(true);
        truck.getloaded();
        truck.setloaded(false);
        truck.getloaded();
    }

}