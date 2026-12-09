package org.example;

public class MainOOP {

    public static void main(String[] args) {
        Car bmw = new Car(150f,5000,"White",new byte[]{1,10,100,0});
        //bmw.stopobject();
        bmw.engine.setValues(false,200);
        bmw.engine.info();

        Truck truck = new Truck(150f,3000,"White",true);
        truck.engine.setValues(true,1);
        truck.engine.info();
       // truck.moveobject();
       // truck.setValues(150f,3000,"White",new byte[]{1,10,100,0},true);
        //System.out.println(truck.getValues());

        Car flyCar = new Car(250f,1000,"Blue",new byte[]{3,2,100,0}){
            @Override
            public String  getValues(){
                return "fly car";
            }

            @Override
            public void   moveobject(){
                System.out.println("Object is flying");
            }


        };
        flyCar.moveobject();
    }

}