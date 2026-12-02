package com.maincrafts.contact.contact;

import org.springframework.web.bind.annotation.*;

@RestController
public class contactcontroller{

    @PostMapping("/contact")
    public String handleContact(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("message") String message) {

        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Message: " + message);

        return "Form submitted successfully!";
    }
}