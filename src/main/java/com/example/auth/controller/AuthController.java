package com.example.auth.controller;

import com.example.auth.model.AuthRequest;
import com.example.auth.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    //Spring Security ka component hai jo user credentials validate karta hai.
    private AuthenticationManager authenticationManager;

    @Autowired
    //Custom utility class hogi jo JWT (JSON Web Token) generate karti hai.
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequest authRequest) throws Exception {
        try {
            authenticationManager.authenticate(

                    //UsernamePasswordAuthenticationToken banake credentials bheje jaate hain AuthenticationManager ko.
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getUsername(), authRequest.getPassword()
                    )
            );
        } catch (AuthenticationException e) {
            //Agar credentials galat hain, toh AuthenticationException throw hoti hai.
            throw new Exception("Invalid username or password");
        }

        //Agar authentication successful hai, toh JWT token generate karke return kiya jaata hai.
        String token = jwtUtil.generateToken(authRequest.getUsername());
        return Collections.singletonMap("jwtToken", token);
    }


    @GetMapping("/hello")
    public String hello() {
        return "Welcome! You are authenticated.";
    }

}
