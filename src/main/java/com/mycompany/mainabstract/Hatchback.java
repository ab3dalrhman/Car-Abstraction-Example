
package com.mycompany.mainabstract;

public class Hatchback extends Car {

    public Hatchback(int numberOfWheels, float hight, float weight) {
        super(numberOfWheels, hight, weight);
    }

    @Override
    void autopilot() {
        System.out.println("Hachback autopilot ");
    }

    @Override
    void streemingService() {
        System.out.println("Hachback streemingService ");
    }

    @Override
    void parkingSensors() {
        System.out.println("Hachback parkingSensors ");

    }

  
}
