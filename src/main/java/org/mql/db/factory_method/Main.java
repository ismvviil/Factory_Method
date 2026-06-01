package org.mql.db.factory_method;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public Main(){
        exp01();
    }

    void exp01(){


        VehicleFactory twoWheelerFactory = new TwoWheelerFactory();

        Client twoWheelerClient = new Client(twoWheelerFactory);

        Vehicle twoWheeler = twoWheelerClient.getVehicle();
        twoWheeler.printVehicle();

        VehicleFactory fourWheelerFactory = new FourWheelerFactory();

        Client fourWheelerClient = new Client(fourWheelerFactory);

        Vehicle fourWheeler = fourWheelerClient.getVehicle();
        fourWheeler.printVehicle();


    }

    static void main() {
        new Main();
    }
}
