package Polymorphism;

public class Testclass {
    public static void main(String[] args) {
        Car c = new Car();
        vehicle v = new vehicle();
        //vehicle vCar = new Car();
        // Car vc = new vehicle();  but in object
        //Object ref = new vehicle();

        plane p = new plane();
        //castTest(c);
        // castTest(v);


    }

    public static void castTest(vehicle veh) {
        Car cvehicle = (Car) veh;
        cvehicle.start();
    }

}