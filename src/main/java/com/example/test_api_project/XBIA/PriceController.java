package com.example.test_api_project.XBIA;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/traffi")
public class PriceController {
    @Autowired
    CostService costService;
    @GetMapping("/caluclate")
    public  double caluclateTrafficCost(@RequestParam double callDuration,
                                        @RequestParam double ratePerMin ){
        return costService.getPrice(callDuration,ratePerMin);
    }
}
