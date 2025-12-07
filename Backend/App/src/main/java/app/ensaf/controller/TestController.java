package app.ensaf.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "This is a public endpoint - No authentication needed";
    }

    @GetMapping("/private")
    public String privateEndpoint() {
        return "This is a private endpoint - You are authenticated!";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "This is an admin endpoint - You have ADMIN role!";
    }
}