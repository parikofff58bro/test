package org.example;

public class Truck extends Transport {


    private boolean isloaded;

    public Truck(float speed,int weight,String color,boolean isloaded) {
        super(speed,weight,color);

        System.out.println(super.getValues());

}

    public void setloaded(boolean isloaded){

        this.isloaded = isloaded;
    }

    public void getloaded(){

        if (isloaded)
            System.out.println("Truck is loaded!");
        else
            System.out.println("Truck is NOT loaded!");
    }
}
