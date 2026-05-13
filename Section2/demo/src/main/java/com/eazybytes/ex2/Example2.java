package com.eazybytes.ex2;


import com.eazybytes.ex2.beans.Vehicle;
import com.eazybytes.ex2.config.AnotherProjectConfig;
import com.eazybytes.ex2.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example2{
    static void main() {

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        /*var context = new AnnotationConfigApplicationContext(ProjectConfig.class, AnotherProjectConfig.class);*/

        var veh = context.getBean("audiVehicle", Vehicle.class);
        System.out.println("Vehicle name from Spring Context is " + veh.getName());

        var vehicle = (Vehicle)context.getBean("teslaVehicle");
        System.out.println("Vehicle name from Spring Context is " + vehicle.getName());

        var veh1 = (Vehicle)context.getBean("myFavouriteVehicle");
        System.out.println("Vehicle name from Spring Context is " + veh1.getName());

        var veh2 = context.getBean(Vehicle.class);
        System.out.println("Vehicle name from Spring Context is " + veh2.getName());

        String helloWorld = context.getBean(String.class);
        System.out.println("Print the message " + helloWorld);

        Integer luckyNumber = context.getBean(Integer.class);
        System.out.println("My lucky number is " + luckyNumber);

    }
}
