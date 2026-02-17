package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Random;

@RestController
public class task {
    private  Random random = new Random();

    @GetMapping("/")
    public String getRandomText() {

       int randomInt = random.nextInt(3);
       switch (randomInt) {
           case 0:
               return "Hello Word";
           case 1:
                return LocalDate.now().toString();
           case 2:

                 return "Mira Assi";
           default:
                 return "Error";
       }


   }

}
