package com.system.rest.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PagesController {
    @GetMapping("/ingredients")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public String ingredients(){
        return "forward:/pages/ingredients.html";
    }
    @GetMapping("/dishes")
    public String dishes(){
        return "forward:/pages/dishes.html";
    }
    @GetMapping("/order")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'WAITRESS')")
    public String order(){return "forward:/pages/order.html";}
    @GetMapping("/orders")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'WAITRESS', 'COOK')")
    public String orders(){return "forward:/pages/orders.html";}
    @GetMapping("/kitchenScreen")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'WAITRESS', 'COOK')")
    public String screen(){return "forward:/pages/kitchenScreen.html";}
    @GetMapping("/navigation")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'WAITRESS', 'COOK', 'STOCKKEEPER', 'SENIOR_STOCKKEEPER')")
    public String navigation(){return "forward:/pages/navigation.html";}
    @GetMapping("/login")
    public String login(){return "forward:/pages/login.html";}
    @GetMapping("/profile")
    public String profile(){return "forward:/pages/profile.html";}
    @GetMapping("/users")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public String users(){return "forward:/pages/users.html";}


}
