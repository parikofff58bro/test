package org.example;

public class Truck extends Transport {


    private boolean isloaded;

    public Truck(float speed,int weight,String color,boolean isloaded) {
        super(speed,weight,color);

        //System.out.println(super.getValues());

}



public void  setValues(float speed,int weight,String color, byte[] coordinates,boolean isloaded){
    super.speed =  speed;
    super.weight =  weight;
    super.color =  color;
    super.coordinates =  coordinates;
    this.isloaded = isloaded;

}

@Override
public String  getValues(){

    String info = super.getValues();

return  info +"/n"+ getloaded();

}

    public void setloaded(boolean isloaded){

        this.isloaded = isloaded;
    }

    public  String getloaded(){

        if (isloaded)
            return "Truck is loaded!";
        else
            return "Truck is NOT loaded!";
    }

    @Override
    public void  moveobject(){
        System.out.println("Object is moving");
    }

    @Override
    public void stopobject() {

    }
}
