package com.lithan.ac.springboot_car_portal_demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.lithan.ac.springboot_car_portal_demo.daos.CarRepository;
import com.lithan.ac.springboot_car_portal_demo.entities.Car;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CarRepository carRepository;

    public DataInitializer(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Add sample cars to the database
        Car car1 = new Car();
        car1.setMake("Toyota");
        car1.setModel("Corolla");
        car1.setPrice("$15,000");
        car1.setRegisteration("2020");
        carRepository.save(car1);

        Car car2 = new Car();
        car2.setMake("Honda");
        car2.setModel("Civic");
        car2.setPrice("$18,000");
        car2.setRegisteration("2021");
        carRepository.save(car2);

        Car car3 = new Car();
        car3.setMake("Ford");
        car3.setModel("Focus");
        car3.setPrice("$12,000");
        car3.setRegisteration("2019");
        carRepository.save(car3);

        Car car4 = new Car();
        car4.setMake("BMW");
        car4.setModel("X5");
        car4.setPrice("$45,000");
        car4.setRegisteration("2022");
        carRepository.save(car4);

        Car car5 = new Car();
        car5.setMake("Mercedes-Benz");
        car5.setModel("C-Class");
        car5.setPrice("$40,000");
        car5.setRegisteration("2021");
        carRepository.save(car5);

        Car car6 = new Car();
        car6.setMake("Audi");
        car6.setModel("A4");
        car6.setPrice("$35,000");
        car6.setRegisteration("2020");
        carRepository.save(car6);

        System.out.println("Sample cars have been loaded into the database!");
    }
}
