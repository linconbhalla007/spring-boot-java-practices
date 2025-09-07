package com.example.test_api_project.XBIA;


import org.springframework.stereotype.Service;

@Service
public class CostService {
    public double getPrice (double callDuration, double perMin){
        return  callDuration * perMin;
    }
}
