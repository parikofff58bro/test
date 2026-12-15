package org.example;

public abstract class Transport {

    protected float speed;
    protected int weight;
    protected String color;
    protected byte[] coordinates;
    public Engine engine = new Engine();


    class Engine {

     private  boolean isReady;
     private int km;

     public void setValues(boolean isReady,int km){
         this.isReady = isReady;
         this.km = km;
     }

        public void isReady(boolean isReady){
            this.isReady = isReady;
        }

        public void info (){
            if (this.isReady)
                System.out.println("Engine is very good");
            else
                System.out.println("Engine is damage. He has already driven " + km + "km.");
        }

    }

    public Transport() {    }


    public Transport(float _speed,int _weight,String _color, byte[] _coordinates) {

        System.out.println("Object is created");
        setValues(_speed,_weight,_color,_coordinates);
       // System.out.println(getValues());
    }

    public Transport(float _speed,int _weight,String _color) {

        //System.out.println("Object is created");
        speed =  _speed;
        weight =  _weight;
        color =  _color;
        coordinates = new byte[0];
        //System.out.println(getValues());
    }


    public void  setValues(float speed,int weight,String color, byte[] coordinates){
        this.speed =  speed;
        this.weight =  weight;
        this.color =  color;
        this.coordinates =  coordinates;
    }

    public String  getValues(){

        String info = "speed:"+speed+" weight:"+weight + " color:"+color+"\n";


        String infoCoordinates ="Coordinates:\n";
        if (coordinates.length>0) {
        for (byte el: coordinates){

            infoCoordinates += el+"\n";
        }
            return info+ infoCoordinates;
        }
                return info;



    }

    public abstract void  moveobject();
    public abstract void  stopobject();
}
