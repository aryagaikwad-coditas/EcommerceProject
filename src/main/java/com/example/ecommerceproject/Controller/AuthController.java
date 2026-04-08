package com.example.ecommerceproject.Controller;

import com.example.ecommerceproject.Service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final JwtService jwtService;

    @GetMapping("/generate-token")
    public Map<String , String > generateToken(@RequestParam String username){
        String token =  jwtService.generateToken(username);
        return Map.of("token" , token);
    }
}
