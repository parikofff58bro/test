package org.example;

public class Car extends Transport {

    public Car(float _speed,int _weight,String _color, byte[] _coordinates) {

        //System.out.println("Object is created");
        setValues(_speed,_weight,_color,_coordinates);
        System.out.println(getValues());
    }

    @Override
    public void moveobject() {
        System.out.println("Object is moving");
    }

    @Override
    public void stopobject() {
        System.out.println("Object is stop");

    }
}
