package spring_security_jwt_auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/api/user/dashboard")
    public String userDashboard() {
        return "Welcome USER! You have access to the user dashboard.";
    }
}