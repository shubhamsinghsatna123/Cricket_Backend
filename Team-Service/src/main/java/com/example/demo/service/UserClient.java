package com.example.demo.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Component
@FeignClient(url="http://localhost:9090", name="User-Service")
public interface UserClient {
	
    @DeleteMapping("/user/delete10")
    ResponseEntity<String> deleteCaptain(@RequestParam Long mobile);
}


