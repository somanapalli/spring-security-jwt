package com.example.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.AuthRequest;
import com.example.entity.Users;
import com.example.repository.UserDetailsRepository;
import com.example.util.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserDetailsRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;
   
    // ✅ Register API
    @PostMapping("/register")
    public String registerUser(@RequestBody Users user) {
        // Encode password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Default role if not provided
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("ROLE_USER");
        }

        userRepository.save(user);
        return "User registered successfully!";
    }
    
    @PostMapping("/login")
    public String login(@RequestBody AuthRequest authRequest) {
      try {
    	authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
    	
    	//TO-DO CREATE JWT-TOKEN
    	
    	
    	return jwtUtil.generateToken(authRequest.getUsername());
      }
      catch(Exception e)
      {
    	  throw e;
      }
    }
    
}
