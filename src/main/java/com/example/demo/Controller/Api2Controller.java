package com.example.demo.Controller;

import com.example.demo.Services.RandomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path ="/random")
public class Api2Controller {
    @Autowired
    private RandomService randomService;

    @GetMapping("/{num1}/{num2}")
    public Integer get(@PathVariable int num1, @PathVariable int num2) {

        return randomService.RandomInt(num1,num2);
    }
}
