package com.example.demo.Services;

import org.springframework.stereotype.Service;

@Service
public class CalService {
    double sum=0;
    public String calculate(double num1, double num2, String op) {
        switch (op) {
            case "+":
                sum=num2+num1;
                break;
            case "-":
                sum=num1-num2;
                break;
            case "*":
                sum=num2*num1;
                break;
            case "/":
                sum=num1/num2;
                break;
            default:
                return "Error";

        }
        return String.valueOf(sum);
    }

}
