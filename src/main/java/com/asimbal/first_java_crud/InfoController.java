package com.asimbal.first_java_crud;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class InfoController {

    @GetMapping("/api/info")
    public Map<String, String> getInfo() {
        return Map.of(
                "studentId", "70209",
                "applicationName", "First Java CRUD REST",
                "version", "1.0.0"
        );
    }
}
