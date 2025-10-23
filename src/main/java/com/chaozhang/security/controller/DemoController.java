package com.chaozhang.security.controller;

import com.chaozhang.security.common.entity.AuthenticationResponse;
import com.chaozhang.security.common.entity.RegisterRequest;
import com.chaozhang.security.common.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/demo")
@RequiredArgsConstructor
public class DemoController {

    @GetMapping("sayHello")
    public ResponseEntity<String> sayHello() {
        return ResponseEntity.ok("Hello from Secured Controller");
    }
    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(@RequestBody RegisterRequest request){
        return ResponseEntity.ok(authenticationService.register(request));
    }
}
