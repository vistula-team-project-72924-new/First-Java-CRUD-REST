package com.example.crudwithvaadin;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/info")
public class InfoController {

    @Value("${spring.application.name:crud-with-vaadin}")
    private String applicationName;

    @Value("${app.version:1.0.0}")
    private String version;

    @GetMapping
    public Map<String, String> info() {
        return Map.of(
                "studentId", "72924",
                "applicationName", applicationName,
                "version", version
        );
    }
}