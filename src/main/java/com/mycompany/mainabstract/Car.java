package com.mycompany.mainabstract;


public abstract class Car {
    
    public int numberOfWheels ;
    public float hight;
    public float weight ;

    public Car() {
    }
    public Car(int numberOfWheels, float hight, float weight) {
        this.numberOfWheels = numberOfWheels;
        this.hight = hight;
        this.weight = weight;
    }

    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    public void setNumberOfWheels(int numberOfWheels) {
        this.numberOfWheels = numberOfWheels;
    }

    public float getHight() {
        return hight;
    }

    public void setHight(float hight) {
        this.hight = hight;
    }

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }
    
    
    
    abstract void autopilot();
    abstract void streemingService();
    abstract void parkingSensors();
    
}


