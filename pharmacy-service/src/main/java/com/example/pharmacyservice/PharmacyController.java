package com.example.pharmacyservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PharmacyController {

    @Value("${app.branch-name}")
    private String branchName;

    @Value("${app.hotline}")
    private String hotline;

    @GetMapping("/api/pharmacy/config")
    public Map<String, String> getConfig() {
        return Map.of(
                "branchName", branchName,
                "hotline", hotline
        );
    }
}
