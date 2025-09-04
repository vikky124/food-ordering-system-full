package com.example.foodorder;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.foodorder.dto.AddMenuItemRequest;
import com.example.foodorder.dto.CreateRestaurantRequest;
import com.example.foodorder.dto.CreateUserRequest;
import com.example.foodorder.service.RestaurantService;
import com.example.foodorder.service.UserService;

import java.math.BigDecimal;


@SpringBootApplication
public class FoodOrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodOrderApplication.class, args);
    }

    @Bean
    CommandLineRunner demo(RestaurantService restaurantService, UserService userService) {
        return args -> {
            CreateRestaurantRequest r1 = new CreateRestaurantRequest();
            r1.name = "R1";
            r1.rating = 4.5;
            r1.maxNoOrders = 5;
            var rr1 = restaurantService.onboard(r1);
            restaurantService.addMenuItem(rr1.getId(), new AddMenuItemRequest("Veg Biryani", new BigDecimal("100")));
            restaurantService.addMenuItem(rr1.getId(), new AddMenuItemRequest("Chicken Biryani", new BigDecimal("150")));


            CreateRestaurantRequest r2 = new CreateRestaurantRequest();
            r2.name = "R2";
            r2.rating = 4.0;
            r2.maxNoOrders = 5;
            var rr2 = restaurantService.onboard(r2);
            restaurantService.addMenuItem(rr2.getId(), new AddMenuItemRequest("Idli", new BigDecimal("10")));
            restaurantService.addMenuItem(rr2.getId(), new AddMenuItemRequest("Dosa", new BigDecimal("50")));
            restaurantService.addMenuItem(rr2.getId(), new AddMenuItemRequest("Veg Biryani", new BigDecimal("80")));
            restaurantService.addMenuItem(rr2.getId(), new AddMenuItemRequest("Chicken Biryani", new BigDecimal("175")));


            CreateRestaurantRequest r3 = new CreateRestaurantRequest();
            r3.name = "R3";
            r3.rating = 4.9;
            r3.maxNoOrders = 1;
            var rr3 = restaurantService.onboard(r3);
            restaurantService.addMenuItem(rr3.getId(), new AddMenuItemRequest("Idli", new BigDecimal("15")));
            restaurantService.addMenuItem(rr3.getId(), new AddMenuItemRequest("Dosa", new BigDecimal("30")));
            restaurantService.addMenuItem(rr3.getId(), new AddMenuItemRequest("Gobi Manchurian", new BigDecimal("150")));
            restaurantService.addMenuItem(rr3.getId(), new AddMenuItemRequest("Chicken Biryani", new BigDecimal("175")));


            CreateUserRequest u1 = new CreateUserRequest();
            u1.name = "Ashwin";
            userService.createUser(u1);

            CreateUserRequest u2 = new CreateUserRequest();
            u2.name = "Harish";
            userService.createUser(u2);

            CreateUserRequest u3 = new CreateUserRequest();
            u3.name = "Shruthi";
            userService.createUser(u3);

            CreateUserRequest u4 = new CreateUserRequest();
            u4.name = "Diya";
            userService.createUser(u4);


        };
    }
}
