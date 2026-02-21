package com.example.demo.Services;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class RandomService {
    public Integer RandomInt(int min, int max) {
        Random rand = new Random();
        return rand.nextInt(min,max) ;
    }
}
