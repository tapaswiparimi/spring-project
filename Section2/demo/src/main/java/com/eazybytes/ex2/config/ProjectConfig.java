package com.eazybytes.ex2.config;


import com.eazybytes.ex2.beans.Vehicle;
import org.springframework.context.annotation.*;


@Configuration
@Import({AnotherProjectConfig.class})
public class ProjectConfig {
    @Bean(name = "teslaVehicle")
    Vehicle vehicle1() {
        var veh = new Vehicle();
        veh.setName("Tesla");
        return veh;
    }
    @Primary
    @Bean(value = "audiVehicle")
    Vehicle vehicle2() {
        var veh = new Vehicle();
        veh.setName("Audi");
        return veh;
    }
    @Bean({"hondaVehicle","myFavouriteVehicle"})
    @Description("This is a Vehicle class Bean")
    Vehicle vehicle3() {
        var veh = new Vehicle();
        veh.setName("Honda");
        return veh;
    }
}
