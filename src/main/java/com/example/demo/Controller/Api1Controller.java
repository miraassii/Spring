package com.example.demo.Controller;

import com.example.demo.DTO.CalDTO;
import com.example.demo.Services.CalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/calculator")
public class Api1Controller {
    @Autowired
    private CalService calService;

    @PostMapping("")
    public String calculator(@RequestBody CalDTO calDTO) {

        return "Value:" + calService.calculate(calDTO.getNum1(),calDTO.getNum2(),calDTO.getOp()) + " equationText: " + calDTO.getNum1() + calDTO.getOp()+ calDTO.getNum2();
    }

}
