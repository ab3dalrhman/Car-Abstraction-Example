
package com.mycompany.mainabstract;


public class SUV extends Car {

    public SUV(int numberOfWheels, float hight, float weight) {
        super(numberOfWheels, hight, weight);
    }

    @Override
    void autopilot() {
        System.out.println("SUV autopilot");
    }

    @Override
    void streemingService() {
        System.out.println("SUV streemingService");

    }

    @Override
    void parkingSensors() { 
        System.out.println("SUV parkingSensors");

    }
  
    
}
