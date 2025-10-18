package com.example.productapi.Controller;

import com.example.productapi.Services.AmazonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/amazon")
public class AmazonController {

    @Autowired
    private AmazonService amazonService;

    @GetMapping("/search")
    public String searchProducts(@RequestParam String query) throws Exception {
        return amazonService.searchProducts(query).get(); // waits for async response
    }
}
